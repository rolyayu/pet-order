package org.rolyayu.orderservice.orders;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.kafka.support.SendResult;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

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
    public String sendOrder(@RequestBody Order order) throws ExecutionException, InterruptedException {
        String key = UUID.randomUUID().toString();
        Message<Order> orderMessage = MessageBuilder.withPayload(order)
                .setHeader(KafkaHeaders.TOPIC,orderTopic.name())
                .setHeader(KafkaHeaders.KEY,key)
                .build();
        CompletableFuture<SendResult<String, Order>> send = kafkaTemplate.send(orderMessage);
        send.get();
        return key;
    }
}
