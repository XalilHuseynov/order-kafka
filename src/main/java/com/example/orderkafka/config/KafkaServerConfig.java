package com.example.orderkafka.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.EmbeddedKafkaZKBroker;

@Configuration
public class KafkaServerConfig {

    @Bean
    public EmbeddedKafkaBroker embeddedKafkaBroker() {
        EmbeddedKafkaZKBroker broker = new EmbeddedKafkaZKBroker(1)
                .kafkaPorts(9092);

        broker.brokerProperty("listeners", "PLAINTEXT://localhost:9092");
        broker.brokerProperty("auto.create.topics.enable", "true");

        return broker;
    }
}
