package org.rolyayu.stockservice.kafka;

import lombok.extern.slf4j.Slf4j;
import org.rolyayu.orderservice.orders.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderTopicConsumer {

    @KafkaListener(groupId = "${spring.kafka.consumer.group-id}", topics = "${spring.kafka.topic.name}")
    private void consume(
            @Payload Order order,
            @Header(KafkaHeaders.RECEIVED_PARTITION) String partition
            ) {
       log.info("ORder {} partition {}", order, partition);
    }
}
