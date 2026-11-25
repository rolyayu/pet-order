package org.rolyayu.orderservice.orders;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final KafkaTemplate<String, Order> kafkaTemplate;

    private final NewTopic orderTopic;

    @GetMapping
    public String get() {
        return "Hello from orders";
    }

    @PostMapping
    public String sendOrder(@RequestBody Order order) {
        Message<Order> orderMessage = MessageBuilder.withPayload(order)
                .setHeader(KafkaHeaders.TOPIC,orderTopic.name())
                .build();
        kafkaTemplate.send(orderMessage);
        return String.valueOf(order.getId());
    }
}
