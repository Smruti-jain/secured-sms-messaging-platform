package com.telco.smsplatform.kafka.consumer;

import com.telco.smsplatform.db.service.InternalDbService;
import com.telco.smsplatform.kafka.payload.SmsPayload;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class KafkaConsumerServiceTest {

    @Test
    void testConsumeMessage() {
        InternalDbService dbService = Mockito.mock(InternalDbService.class);
        KafkaConsumerService consumer = new KafkaConsumerService(dbService);
        SmsPayload payload = new SmsPayload(
                "ack123",
                1,
                9876543210L,
                "Hello"
        );
        consumer.consumeMessage(payload);
        Mockito.verify(dbService, Mockito.times(1))
                .insertSendMsg(9876543210L, "Hello", 1);
    }
}
