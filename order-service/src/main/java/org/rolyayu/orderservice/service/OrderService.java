package org.rolyayu.orderservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.NewTopic;
import org.rolyayu.orderservice.domain.Order;
import org.rolyayu.orderservice.domain.OrderStatus;
import org.rolyayu.orderservice.mapper.OrderMapper;
import org.rolyayu.orderservice.orders.OrderCreatedEvent;
import org.rolyayu.orderservice.orders.OrderUpdatedEvent;
import org.rolyayu.orderservice.repo.OrderRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;
    private final KafkaTemplate<String,Object> template;
    private final NewTopic orderChangedTopic;
    private final OrderMapper mapper;

    public String saveOrder(Order order) {
        try {
            Order saved = repository.save(order);
            log.info("Saved order with id {} for user {}",saved.getId(),saved.getUserEmail());
            OrderCreatedEvent createdEvent = mapper.mapOrderToCreatedEvent(saved);
            log.info("Sending OrderCreatedEvent for order {}...", saved.getId());
            Message<OrderCreatedEvent> message = MessageBuilder.withPayload(createdEvent)
                    .setHeader(KafkaHeaders.TOPIC,orderChangedTopic.name())
                    .setHeader(KafkaHeaders.KEY,saved.getId())
                    .build();
            template.send(message);
            return saved.getId();
        } catch (Exception e) {
            log.info("Cannot save order due to exception", e);
            throw new RuntimeException("Unable to save order due to exception",e);
        }
    }

    public Order updateOrder(Order order) {
        try {
            Order found = repository.findById(order.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Order with id " + order.getId() + " not found"));
            if (List.of(OrderStatus.SUCCESS,OrderStatus.IN_PROGRESS).contains(found.getStatus())) {
                throw new IllegalStateException("Unable update order with statuses SUCCESS and IN_PROGRESS");
            }
            if (!order.getUserEmail().equals(found.getUserEmail())) {
                throw new IllegalAccessException("User " + order.getUserEmail() + " cannot update order " + order.getId());
            }
            found.setGoods(order.getGoods());
            found.setStatus(OrderStatus.CREATED);
            Order saved = repository.save(found);
            OrderUpdatedEvent orderUpdateEvent = mapper.mapOrderToUpdatedEvent(saved);
            Message<OrderUpdatedEvent> message = MessageBuilder.withPayload(orderUpdateEvent)
                    .setHeader(KafkaHeaders.TOPIC, orderChangedTopic.name())
                    .setHeader(KafkaHeaders.KEY, saved.getId())
                    .build();
            log.info("Sending OrderUpdatedEvent for order {}...", saved.getId());
            template.send(message);
            return saved;
        } catch (Exception e) {
            log.info("Cannot update order due to exception", e);
            throw new RuntimeException("Unable to save order due to exception",e);
        }
    }

    public List<Order> findOrdersByEmail(String email) {
        log.info("Fetching all orders for user with email {}",email);
        return repository.findAllByUserEmail(email);
    }
}
