package com.project.request;

import com.project.domain.UserRole;
import lombok.Data;

@Data
public class LoginOtpRequest {
    private String email;
    private String otp;
    private UserRole role;
}
