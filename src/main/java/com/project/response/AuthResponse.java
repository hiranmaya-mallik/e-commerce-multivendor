package com.project.response;

import com.project.domain.UserRole;
import lombok.Data;


@Data
public class AuthResponse {

    private String jwt;
    private String message;
    private UserRole role;
}
