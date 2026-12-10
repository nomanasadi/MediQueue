package com.mediqueue.userservice.service;

import com.mediqueue.userservice.dto.AuthResponse;
import com.mediqueue.userservice.dto.LoginRequest;
import com.mediqueue.userservice.dto.RegisterRequest;
import com.mediqueue.userservice.dto.UserResponse;

public interface AuthService {

    UserResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}