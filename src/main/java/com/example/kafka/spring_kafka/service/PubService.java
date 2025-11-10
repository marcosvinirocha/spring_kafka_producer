package com.example.kafka.spring_kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.support.GenericMessage;
import org.springframework.stereotype.Service;

@Service
public class PubService {

    @Autowired
    private KafkaTemplate<String, String> producerTemplate;

    public void send (String message) {

        System.out.println("Message sent to Kafka topic: " + message);
        producerTemplate.send( new GenericMessage<>(message));
    }
    
}
