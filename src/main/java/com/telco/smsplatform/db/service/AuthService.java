package com.telco.smsplatform.db.service;

import com.telco.smsplatform.db.dto.SignupResponse;

public interface AuthService {
    String login(String username, String password);

    SignupResponse signup(String username, String password);
}
