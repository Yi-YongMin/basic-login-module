package com.example.basiclogin.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * /api/auth/register 의 요청 DTO.
 * - username        : 아이디
 * - password        : 비밀번호
 * - confirmPassword : 비밀번호 재확인
 */
@Getter
@Setter
public class RegisterRequest {
    private String username;
    private String password;
    private String confirmPassword;
}
