package com.project.service;

import com.project.domain.UserRole;
import com.project.request.LoginRequest;
import com.project.response.AuthResponse;
import com.project.response.SignUpRequest;

public interface AuthService {

    void sentLoginOtp(String email, UserRole role) throws Exception;
    String createUser(SignUpRequest req) throws Exception;
    AuthResponse signing(LoginRequest req);
}
