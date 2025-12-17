package com.example.basiclogin.core;

import java.util.Map;

/**
 * Kakao / Google / Naver 등 각 OAuth2 Provider 의 사용자 정보를
 * 공통 인터페이스로 추상화하기 위한 타입.
 *
 * - 구현체 예:
 *   - KakaoUserInfo
 *   - GoogleUserInfo
 */
public interface OAuth2UserInfo {

    /**
     * Provider 가 부여하는 고유 사용자 ID.
     * - Kakao: id
     * - Google: sub
     */
    String getProviderUserId();

    /**
     * 사용자 이메일 (제공하지 않는 Provider일 경우 null 가능).
     */
    String getEmail();

    /**
     * 사용자 이름/닉네임.
     */
    String getName();

    /**
     * 원본 Attribute 전체를 보고 싶을 때 사용할 수 있는 Map.
     * (필요 없으면 구현체에서 Collections.emptyMap() 반환해도 된다.)
     */
    Map<String, Object> getAttributes();
}