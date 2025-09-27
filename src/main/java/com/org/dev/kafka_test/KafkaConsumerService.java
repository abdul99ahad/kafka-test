package com.org.dev.kafka_test;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "test-topic", groupId = "group-1")
    public void handleMessage(String message) {
        System.out.println("message:" + message);
    }
}
