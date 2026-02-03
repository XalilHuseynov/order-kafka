package com.example.orderkafka.service;

import com.example.orderkafka.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class OrderProducer {

    @Autowired
    private KafkaTemplate<String,Object> kafkaTemplate;

    private int idCounter=101;

    @Scheduled(fixedRate = 2000)
    public void createOrder(){
        String userId = "user_"+(new Random().nextInt(10)+1);
        double randomAmount = 100+Math.random()*1400;

        Order order = new Order(idCounter++,randomAmount,"CREATED");
        kafkaTemplate.send("ecommerce-orders",userId,order);
        System.out.println("Sent for : "+userId+" ----- Amount : "+randomAmount);


    }


}
