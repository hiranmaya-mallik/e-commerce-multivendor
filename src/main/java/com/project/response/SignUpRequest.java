package com.project.response;

import lombok.Data;

@Data
public class SignUpRequest {

    private String email;
    private String fullName;
    private String otp;

}
