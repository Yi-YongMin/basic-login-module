package com.example.basiclogin.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * /api/auth/login 의 응답 DTO.
 * - accessToken : JWT
 * - username    : 로그인한 사용자 아이디
 */
@Getter
@Setter
public class LoginResponse {
    private String accessToken;
    private String username;
}