package com.example.basiclogin.core;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
import java.util.Collections;

/**
 * basic-login-module 이 외부(각 프로젝트)와 주고받는
 * "로그인된 사용자 최소 정보" 표현 객체.
 *
 * - 모듈 내부에서는 User 엔티티를 직접 모르고,
 *   이 BasicUserInfo 만 다루도록 설계한다.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BasicUserInfo {
    /**
     * 애플리케이션에서 사용하는 사용자 PK.
     * (Long이 아닌 다른 타입을 쓰고 싶으면 제네릭으로 바꿀 여지가 있지만,
     *  일단 Long 기준으로 통일해두고, 필요하면 나중에 확장하는 게 좋다.)
     */
    private Long id;

    /**
     * 로그인에 사용하는 아이디(또는 이메일).
     */
    private String username;

    /**
     * 이 계정이 어떤 Provider(LOCAL, KAKAO, GOOGLE 등)를 통해 생성되었는지.
     */
    private AuthProvider provider;

    /**
     * 권한/역할 목록 (ex. ROLE_USER, ROLE_ADMIN).
     * 필요 없다면 비워두어도 된다.
     */
    @Builder.Default
    private Collection<String> roles = Collections.emptyList();
}
