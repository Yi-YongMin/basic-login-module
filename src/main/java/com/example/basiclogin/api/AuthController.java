package com.example.basiclogin.api;

import com.g2bdemo.basiclogin.dto.*;
import com.g2bdemo.basiclogin.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    /**
     * 로컬 회원가입 (아이디 / 비밀번호)
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        // 간단한 비밀번호 확인 검증은 컨트롤러에서 처리
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("비밀번호와 비밀번호 확인이 일치하지 않습니다."));
        }

        authService.registerLocal(request);
        return ResponseEntity.ok().build();
    }

    /**
     * 로컬 로그인 → JWT 발급
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse response = authService.loginLocal(request);
        return ResponseEntity.ok(response);
    }

    /**
     * 현재 로그인한 사용자 정보 조회
     * - SecurityContext 에 저장된 Authentication 을 기반으로 조회
     */
    @GetMapping("/me")
    public ResponseEntity<MeResponse> me(Authentication authentication) {
        MeResponse response = authService.getMe(authentication);
        if (response == null) {
            // 인증 정보 없음 → 401
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(response);
    }

    /**
     * 로그아웃
     * - JWT 구조에서는 서버 세션을 지우는 개념이 거의 없으므로,
     *   기본 구현은 "성공 응답만" 내려준다.
     * - 클라이언트는 이 응답을 받은 뒤 로컬에 저장된 토큰을 삭제해야 한다.
     * - 나중에 refresh token 을 도입하면, 여기에서 refresh token 무효화 로직을 추가.
     */
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(Authentication authentication) {
        authService.logout(authentication); // 현재는 noop 이라도, hook 을 남겨둔다.
        return ResponseEntity.ok().build();
    }

    // 이후 Kakao / Google 같은 provider 확장은
    // - /login/kakao
    // - /login/google
    // 등의 엔드포인트를 이 컨트롤러 또는 별도 SocialAuthController 에 추가해서 구현하면 된다.
}