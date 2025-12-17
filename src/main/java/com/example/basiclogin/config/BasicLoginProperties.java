package com.example.basiclogin.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * basic-login-module 에서 사용하는 설정 값들.
 *
 * application.yml 예시:
 *
 * basiclogin:
 *   jwt:
 *     secret: "매우_길고_랜덤한_시크릿키를_여기에_설정하세요_최소_32자"
 *     access-token-validity-ms: 1800000   # 30분
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "basiclogin.jwt")
public class BasicLoginProperties {

    /**
     * JWT 서명 시 사용할 시크릿 키.
     * HS256 기준으로 최소 32바이트 이상을 권장.
     */
    private String secret;

    /**
     * Access Token 유효 시간(ms 단위).
     * 기본값: 30분.
     */
    private long accessTokenValidityMs;
}