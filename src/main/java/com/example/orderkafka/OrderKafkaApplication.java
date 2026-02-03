package com.example.orderkafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class OrderKafkaApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderKafkaApplication.class, args);
    }

}
