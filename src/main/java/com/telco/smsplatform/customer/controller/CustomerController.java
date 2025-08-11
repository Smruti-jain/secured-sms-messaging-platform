package com.telco.smsplatform.customer.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.telco.smsplatform.customer.model.CustomerRequest;
import com.telco.smsplatform.customer.model.CustomerResponse;
import com.telco.smsplatform.customer.service.CustomerService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/telco")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/sendmsg")
    public ResponseEntity<CustomerResponse> sendMessage(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody CustomerRequest customerRequest,
            HttpServletRequest request) {

        Integer accountId = (Integer) request.getAttribute("accountId");

        if (accountId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new CustomerResponse("REJECTED", "FAILURE", null));
        }
        try {
            CustomerResponse response = customerService.processMessage(customerRequest, accountId);

            return ResponseEntity.ok(response);
        } catch (JsonProcessingException e) {
            log.warn("There occurred an error while sending this message");
            throw new RuntimeException(e.getMessage());
        }
    }
}
