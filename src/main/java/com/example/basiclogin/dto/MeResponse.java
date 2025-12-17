package com.example.basiclogin.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * /api/auth/me 의 응답 DTO.
 * - username : 현재 로그인 중인 사용자 아이디
 *
 * ※ BasicUserInfo 전체를 노출해도 되지만,
 *   실제 서비스 API 기본 규격은 이렇게 최소 정보만 내려주는 것이 안전함.
 */
@Getter
@Setter
public class MeResponse {
    private String username;
}