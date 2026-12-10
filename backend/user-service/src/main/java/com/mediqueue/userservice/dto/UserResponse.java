package com.mediqueue.userservice.dto;

import java.time.LocalDateTime;

import com.mediqueue.userservice.entity.Role;

public record UserResponse(

    Long id,
    String fullName,
    String email,
    String phone,
    Role role,
    LocalDateTime createdAt

) {}