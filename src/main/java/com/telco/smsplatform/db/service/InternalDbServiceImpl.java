package com.telco.smsplatform.db.service;

import com.telco.smsplatform.db.entity.SendMsgEntity;
import com.telco.smsplatform.db.repository.SendMsgRepository;
import com.telco.smsplatform.db.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class InternalDbServiceImpl implements InternalDbService {

    private final SendMsgRepository sendMsgRepository;

    public InternalDbServiceImpl(SendMsgRepository sendMsgRepository) {
        this.sendMsgRepository = sendMsgRepository;
    }

    @Override
    public SendMsgEntity insertSendMsg(Long mobile, String message, Integer accountId) {
        SendMsgEntity sms = new SendMsgEntity();
        sms.setMobile(mobile);
        sms.setMessage(message);
        sms.setStatus("NEW");
        sms.setReceivedTs(LocalDateTime.now());
        sms.setAccountId(accountId);
        return sendMsgRepository.save(sms);
    }
}

