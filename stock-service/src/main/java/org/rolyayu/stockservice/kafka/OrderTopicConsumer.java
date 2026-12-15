package org.rolyayu.stockservice.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.rolyayu.orderservice.orders.Good;
import org.rolyayu.orderservice.orders.OrderCreatedEvent;
import org.rolyayu.orderservice.orders.OrderUpdatedEvent;
import org.rolyayu.stockservice.exceptions.IncorrectQuantityTypesException;
import org.rolyayu.stockservice.exceptions.NotEnoughProductsException;
import org.rolyayu.stockservice.exceptions.ProductsNotFoundException;
import org.rolyayu.stockservice.service.ProductService;
import org.springframework.kafka.annotation.BackOff;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.retrytopic.DltStrategy;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.kafka.support.serializer.DeserializationException;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@RetryableTopic(
        attempts = "4",
        backOff = @BackOff(delay = 2000, multiplier = 2),
        dltStrategy = DltStrategy.FAIL_ON_ERROR,
        numPartitions = "3",
        replicationFactor = "2",
        exclude = {RuntimeException.class, DeserializationException.class}
)
@KafkaListener(groupId = "${spring.kafka.consumer.group-id}", topics = "${spring.kafka.topics.order_create_update_topic}")
public class OrderTopicConsumer {

    private final ProductService service;

    @KafkaHandler
    private void handleCreatedEvent(
            @Payload OrderCreatedEvent order) {
        Map<String, BigDecimal> artsWithQuantity = order.getGoods().stream()
                .collect(Collectors.toMap(good -> good.getGoodArt().toString(), Good::getQuantity));
        // TODO send respective events
        try {
            service.reserveProducts(artsWithQuantity, String.valueOf(order.getId()));
        } catch (NotEnoughProductsException e) {
            throw new RuntimeException(e);
        } catch (ProductsNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IncorrectQuantityTypesException e) {
            throw new RuntimeException(e);
        }

    }

    @KafkaHandler
    private void handleUpdatedEvent(
            @Payload OrderUpdatedEvent order,
            @Header(KafkaHeaders.RECEIVED_PARTITION) String partition
    ) {
        log.info("UpdatedOrderEvent {} partition {}", order, partition);
    }

    @DltHandler
    private void handleDtlCreated(
            @Payload OrderCreatedEvent order,
            @Header(value = KafkaHeaders.DLT_EXCEPTION_MESSAGE, required = false) String exceptionMessage,
            @Header(value = KafkaHeaders.DLT_ORIGINAL_TOPIC, required = false) String originalTopic) {
        log.info("Order {} from dlt topic {} with message: {}", order, originalTopic, exceptionMessage);
    }
}
