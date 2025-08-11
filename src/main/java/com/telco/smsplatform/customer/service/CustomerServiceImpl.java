package com.telco.smsplatform.customer.service;

import com.telco.smsplatform.kafka.payload.SmsPayload;
import com.telco.smsplatform.kafka.producer.KafkaProducerService;
import com.telco.smsplatform.customer.model.CustomerRequest;
import com.telco.smsplatform.customer.model.CustomerResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final KafkaProducerService kafkaProducerService;

    public CustomerServiceImpl(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @Override
    public CustomerResponse processMessage(CustomerRequest request, Integer accountId) {

        if (accountId == null) {
            return new CustomerResponse("REJECTED", "FAILURE", null);
        }

        // Generate ACK ID
        String ackId = UUID.randomUUID().toString();

        // Build Kafka payload
        SmsPayload payload = new SmsPayload(
                ackId,
                accountId,
                Long.parseLong(request.getMobile()),
                request.getMessage()
        );

        // Send payload object directly (Kafka will serialize to JSON automatically)
        kafkaProducerService.sendMessage(payload);

        // Return success response
        return new CustomerResponse("ACCEPTED", "SUCCESS", ackId);
    }
}
