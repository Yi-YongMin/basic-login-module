package com.example.basiclogin.dto;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 인증/회원가입 등 각종 에러 응답을 위한 DTO.
 * /api/auth/** 에서 발생하는 예외는 AuthExceptionHandler 가
 * 이 DTO를 사용해 일관된 JSON 형식으로 반환한다.
 *
 * 예시 응답:
 * { "message": "비밀번호가 일치하지 않습니다." }
 */
@Getter
@RequiredArgsConstructor
public class ErrorResponse {
    private final String message;
}