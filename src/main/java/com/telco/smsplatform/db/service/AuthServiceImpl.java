package com.telco.smsplatform.db.service.impl;

import com.telco.smsplatform.db.dto.SignupResponse;
import com.telco.smsplatform.db.entity.UserEntity;
import com.telco.smsplatform.db.repository.UserRepository;
import com.telco.smsplatform.db.service.AuthService;
import com.telco.smsplatform.db.service.InternalDbService;
import com.telco.smsplatform.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(AuthenticationManager authenticationManager, JwtUtil jwtUtil, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String login(String username, String password) {
        Authentication authentication = authenticationManager.authenticate
                (new UsernamePasswordAuthenticationToken(username, password));
        UserEntity userEntity = (UserEntity) authentication.getPrincipal();
        return jwtUtil.generateToken(username, userEntity.getAccountId());
    }

    @Override
    public SignupResponse signup(String username, String password) {
        UserEntity userEntity = userRepository.findByUsername(username).orElse(null);
        if (userEntity != null) throw new IllegalArgumentException("User already exists");
        userEntity = userRepository.save(UserEntity.builder().username(username).password(passwordEncoder.encode(password)).build());
        return new SignupResponse(userEntity.getAccountId(), userEntity.getUsername());
    }
}
