package com.telco.smsplatform.kafka.producer;

import com.telco.smsplatform.kafka.payload.SmsPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaProducerService {

    private static final String TOPIC = "sms-topic";

    private final KafkaTemplate<String, SmsPayload> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, SmsPayload> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(SmsPayload payload) {
        kafkaTemplate.send(TOPIC, payload);
        log.info("Sent message to Kafka topic [{}]: {}", TOPIC, payload.getMessage());
    }
}

