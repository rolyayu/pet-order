package org.rolyayu.orderservice.config;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
@RequiredArgsConstructor
public class KafkaConfig {

    private final Environment environment;

    @Bean
    public NewTopic orderChangedTopic() {
        return TopicBuilder.name(environment.getProperty("spring.kafka.topics.order_create_update_topic"))
                .replicas(3)
                .partitions(3)
                .config(TopicConfig.MIN_IN_SYNC_REPLICAS_CONFIG, "2")
                .build();
    }

    @Bean
    public NewTopic orderRejectedTopic() {
        return TopicBuilder.name(environment.getProperty("spring.kafka.topics.order_rejected_topic"))
                .replicas(3)
                .partitions(3)
                .config(TopicConfig.MIN_IN_SYNC_REPLICAS_CONFIG, "2")
                .build();
    }
}
