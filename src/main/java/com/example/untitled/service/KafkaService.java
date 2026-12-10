package com.example.untitled.service;

import com.example.untitled.dto.AutoPartResponse;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private final KafkaTemplate<String, AutoPartResponse> kafkaTemplate;

    public KafkaService(KafkaTemplate<String, AutoPartResponse> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }


    public void send(String key, AutoPartResponse autoPartResponse) {
        kafkaTemplate.send("auto.events", key, autoPartResponse);
    }
}
