package com.telco.smsplatform.kafka.consumer;

import com.telco.smsplatform.db.service.InternalDbService;
import com.telco.smsplatform.kafka.payload.SmsPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaConsumerService {

    private final InternalDbService internalDbService;

    public KafkaConsumerService(InternalDbService internalDbService) {
        this.internalDbService = internalDbService;
    }

    @KafkaListener(topics = "sms-topic", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeMessage(SmsPayload payload) {
        try {
            log.info("Received message from Kafka: {}", payload);

            internalDbService.insertSendMsg(
                    payload.getMobile(),
                    payload.getMessage(),
                    payload.getAccountId()
            );

            log.info("Message inserted into DB for mobile: {}", payload.getMobile());

        } catch (Exception e) {
            log.error("Error consuming message: {}", e.getMessage(), e);
        }
    }
}
