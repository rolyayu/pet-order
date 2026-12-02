package org.rolyayu.orderservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.NewTopic;
import org.rolyayu.orderservice.domain.Order;
import org.rolyayu.orderservice.mapper.OrderMapper;
import org.rolyayu.orderservice.orders.OrderCreatedEvent;
import org.rolyayu.orderservice.repo.OrderRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;
    private final KafkaTemplate<String,Object> template;
    private final NewTopic orderTopic;
    private final OrderMapper mapper;

    public String saveOrder(Order order) {
        try {
            Order saved = repository.save(order);
            log.info("Saved order with id {} for user {}",saved.getId(),saved.getUserEmail());
            OrderCreatedEvent createdEvent = mapper.mapOrderToCreatedEvent(saved);
            log.info("Sending OrderCreatedEvent for order {}...", saved.getId());
            Message<OrderCreatedEvent> message = MessageBuilder.withPayload(createdEvent)
                    .setHeader(KafkaHeaders.TOPIC,orderTopic.name())
                    .setHeader(KafkaHeaders.KEY,saved.getId())
                    .build();
            template.send(message);
            return saved.getId();
        } catch (Exception e) {
            throw new RuntimeException("Unable to save order due to exception",e);
        }
    }
}
