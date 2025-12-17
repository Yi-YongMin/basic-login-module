package com.example.basiclogin.service;

import com.g2bdemo.basiclogin.core.AuthProvider;
import com.g2bdemo.basiclogin.core.BasicUserInfo;
import com.g2bdemo.basiclogin.core.BasicUserService;
import com.g2bdemo.basiclogin.core.OAuth2LoginService;
import com.g2bdemo.basiclogin.dto.LoginRequest;
import com.g2bdemo.basiclogin.dto.LoginResponse;
import com.g2bdemo.basiclogin.dto.MeResponse;
import com.g2bdemo.basiclogin.dto.RegisterRequest;
import com.g2bdemo.basiclogin.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

/**
 * 인증/회원가입/소셜로그인과 관련된 핵심 비즈니스 로직.
 * - 컨트롤러(AuthController)는 이 서비스만 호출하도록 설계한다.
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final BasicUserService basicUserService;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;
    private final OAuth2LoginService oAuth2LoginService;

    /**
     * LOCAL 회원가입 처리.
     */
    public void registerLocal(RegisterRequest request) {
        basicUserService.registerLocal(request.getUsername(), request.getPassword());
    }

    /**
     * LOCAL 로그인 처리 → JWT 발급.
     */
    public LoginResponse loginLocal(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String accessToken = jwtTokenProvider.generateAccessToken(authentication);

        LoginResponse response = new LoginResponse();
        response.setAccessToken(accessToken);
        response.setUsername(request.getUsername());

        return response;
    }

    /**
     * 현재 로그인 사용자 정보 조회.
     * - SecurityContext 에 있는 Authentication 기준으로 username을 가져와
     *   BasicUserService 를 통해 BasicUserInfo 를 조회한다.
     */
    public MeResponse getMe(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }

        String username = authentication.getName();
        BasicUserInfo info = basicUserService.getUserInfoByUsername(username);
        if (info == null) {
            return null;
        }

        MeResponse response = new MeResponse();
        response.setUsername(info.getUsername());
        return response;
    }

    /**
     * 로그아웃 훅.
     * - JWT 구조에서는 서버 세션이 없기 때문에 기본 구현은 아무 것도 하지 않는다.
     * - refresh token 을 도입하면 여기에서 해당 토큰을 블랙리스트 처리하거나 삭제하도록 확장 가능.
     */
    public void logout(Authentication authentication) {
        // 현재는 noop.
    }

    /**
     * 소셜로그인 (Kakao/Google 등) 확장용.
     * - 아직 구현체가 없으므로, 나중에 OAuth2LoginService 를 구현/주입하면 사용할 수 있다.
     */
    public LoginResponse loginWithOAuth2(AuthProvider provider, String authorizationCode) {
        if (oAuth2LoginService == null) {
            throw new UnsupportedOperationException("OAuth2LoginService is not configured.");
        }

        BasicUserInfo info = oAuth2LoginService.login(provider, authorizationCode);

        // BasicUserInfo 로 Authentication 구성 → JWT 발급
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                info.getUsername(), null, null
        );

        String accessToken = jwtTokenProvider.generateAccessToken(authentication);

        LoginResponse response = new LoginResponse();
        response.setAccessToken(accessToken);
        response.setUsername(info.getUsername());

        return response;
    }
}
