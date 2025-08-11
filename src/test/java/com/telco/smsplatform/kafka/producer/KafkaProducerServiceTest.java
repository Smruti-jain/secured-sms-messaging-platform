package com.telco.smsplatform.kafka.producer;

import com.telco.smsplatform.kafka.payload.SmsPayload;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.kafka.core.KafkaTemplate;

class KafkaProducerServiceTest {

    @Test
    void testSendMessage() {
        KafkaTemplate<String, SmsPayload> kafkaTemplate = Mockito.mock(KafkaTemplate.class);
        KafkaProducerService producer = new KafkaProducerService(kafkaTemplate);

        SmsPayload payload = new SmsPayload(
                "ack123",
                1,
                9876543210L,
                "Hello World"
        );
        producer.sendMessage(payload);

        Mockito.verify(kafkaTemplate, Mockito.times(1))
                .send("sms-topic", payload);
    }
}
