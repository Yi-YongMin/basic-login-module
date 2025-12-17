package com.example.basiclogin.core;

/**
 * Kakao / Google 등 OAuth2 기반 소셜 로그인을 처리하기 위한 서비스 인터페이스.
 *
 * - 실제 구현체는 Provider 별로 나누거나(예: KakaoOAuth2LoginService),
 *   하나의 구현체가 switch(provider) 로 분기하도록 만들어도 된다.
 *
 * - basic-login-module 의 AuthService 는
 *   이 인터페이스를 사용해 "코드 -> 외부 API 호출 -> OAuth2UserInfo -> BasicUserInfo" 흐름을 수행한다.
 */
public interface OAuth2LoginService {

    /**
     * OAuth2 Provider 로그인 플로우를 처리한다.
     *
     * 1. authorizationCode 를 이용해 Provider access token 발급
     * 2. access token 으로 Provider 사용자 정보 조회
     * 3. OAuth2UserInfo 구현체로 파싱
     * 4. BasicUserService.loadOrCreateOAuth2User(provider, userInfo) 호출
     * 5. 최종 BasicUserInfo 반환
     *
     * @param provider          어떤 Provider 인지 (KAKAO, GOOGLE 등)
     * @param authorizationCode OAuth2 Authorization Code
     * @return BasicUserInfo    우리 서비스 기준의 유저 정보
     */
    BasicUserInfo login(AuthProvider provider, String authorizationCode);
}