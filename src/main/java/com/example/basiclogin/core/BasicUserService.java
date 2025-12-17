package com.example.basiclogin.core;

import org.springframework.security.core.userdetails.UserDetailsService;

/**
 * basic-login-module 이 의존하는 "유저 관련 포트(인터페이스)".
 *
 * - 실제 User 엔티티/Repository 에 접근하는 구현체는
 *   각 애플리케이션(다른 서비스들)이 제공한다.
 *
 * - Spring Security 와의 통합을 위해 UserDetailsService 를 함께 상속한다.
 */
public interface BasicUserService extends UserDetailsService {

    /**
     * LOCAL 계정(아이디/비밀번호) 회원가입 처리.
     *
     * 구현체는:
     * - username 중복 여부 검사
     * - 비밀번호 암호화
     * - User 엔티티 생성 및 저장
     * 등의 작업을 수행하면 된다.
     *
     * @throws IllegalArgumentException 중복 아이디 등 비즈니스 에러
     */
    void registerLocal(String username, String rawPassword);

    /**
     * username 으로 BasicUserInfo 조회.
     * - /api/auth/me 같은 API에서 사용.
     *
     * @param username 로그인 아이디
     * @return BasicUserInfo (없으면 예외를 던지거나 null 대신 예외 처리 권장)
     */
    BasicUserInfo getUserInfoByUsername(String username);

    /**
     * 소셜 로그인(OAuth2) 시,
     * provider + provider 사용자 정보(OAuth2UserInfo)를 기반으로
     * 우리 서비스의 User 를 조회하거나 없으면 생성한 뒤,
     * BasicUserInfo 를 반환한다.
     *
     * - Kakao/Google 로그인 구현체가 이 메서드를 호출해
     *   "외부 사용자 → 우리 User" 매핑을 수행하게 된다.
     */
    BasicUserInfo loadOrCreateOAuth2User(AuthProvider provider, OAuth2UserInfo oAuth2UserInfo);
}