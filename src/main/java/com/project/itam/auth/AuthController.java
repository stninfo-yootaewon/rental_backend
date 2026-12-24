package com.project.itam.auth;

import com.project.itam.auth.dto.LoginRequest;
import com.project.itam.auth.dto.SignUpRequest;
import com.project.itam.config.ApiResponse;
import com.project.itam.user.dto.UserResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // 회원가입
    @PostMapping("/signup")
    public ApiResponse signUp(@Valid @RequestBody SignUpRequest req) {
        return ApiResponse.ok(authService.signUp(req));
    }

    // 로그인
    @PostMapping("/login")
    public ApiResponse login(@Valid @RequestBody LoginRequest req, HttpServletRequest request) {
        UserResponse user = authService.login(req);

        HttpSession session = request.getSession();
        request.changeSessionId(); // 세션 고정 공격 방지
        session.setAttribute("userId", user.getUserId());

        return ApiResponse.ok(user);
    }

    // 로그아웃
    @PostMapping("/logout")
    public ApiResponse logout(HttpSession session) {
        session.invalidate();
        return ApiResponse.ok(null);
    }

    // 내 정보
    @GetMapping("/me")
    public ApiResponse me(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        return ApiResponse.ok(authService.getUser(userId));
    }
}
