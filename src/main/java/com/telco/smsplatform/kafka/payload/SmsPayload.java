package com.telco.smsplatform.kafka.payload;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SmsPayload {

    private String ack_id;
    private int accountId;
    private long mobile;
    private String message;
}
