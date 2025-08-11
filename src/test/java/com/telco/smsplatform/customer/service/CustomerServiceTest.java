package com.telco.smsplatform.customer.service;

import com.telco.smsplatform.customer.model.CustomerRequest;
import com.telco.smsplatform.customer.model.CustomerResponse;
import com.telco.smsplatform.kafka.payload.SmsPayload;
import com.telco.smsplatform.kafka.producer.KafkaProducerService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class CustomerServiceTest {

    @Autowired
    private CustomerServiceImpl customerService;

    @MockBean
    private KafkaProducerService kafkaProducerService;

    @Test
    void testProcessMessage_ValidCredentials() {
        CustomerRequest request = new CustomerRequest();
        request.setMobile("9876543210");
        request.setMessage("Hello");
        CustomerResponse response = customerService.processMessage(request, 1);

        assertThat(response.getStatus()).isEqualTo("ACCEPTED");
        assertThat(response.getResponseCode()).isEqualTo("SUCCESS");

        // Capture and verify payload
        ArgumentCaptor<SmsPayload> payloadCaptor = ArgumentCaptor.forClass(SmsPayload.class);
        Mockito.verify(kafkaProducerService, Mockito.times(1)).sendMessage(payloadCaptor.capture());

        SmsPayload sentPayload = payloadCaptor.getValue();
        assertThat(sentPayload.getAccountId()).isEqualTo(1);
        assertThat(sentPayload.getMobile()).isEqualTo(9876543210L);
        assertThat(sentPayload.getMessage()).isEqualTo("Hello");
    }

    @Test
    void testProcessMessage_InvalidCredentials() {
        CustomerRequest request = new CustomerRequest();
        request.setMobile("9876543210");
        request.setMessage("Hello");
        CustomerResponse response = customerService.processMessage(request, null);

        assertThat(response.getStatus()).isEqualTo("REJECTED");
        assertThat(response.getResponseCode()).isEqualTo("FAILURE");

        Mockito.verify(kafkaProducerService, Mockito.times(0)).sendMessage(Mockito.any(SmsPayload.class));
    }
}
