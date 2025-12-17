package com.example.basiclogin.dto;
import lombok.Getter;
import lombok.Setter;

/**
 * /api/auth/login 의 요청 DTO.
 * - username(아이디)
 * - password
 */
@Getter
@Setter
public class LoginRequest {
    private String username;
    private String password;
}