package com.project.itam.interceptor;

import com.project.itam.config.BusinessException;
import com.project.itam.config.CommonErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {

//    https://gngsn.tistory.com/153#google_vignette
//    컨트롤러의 동작 이전에 가로채는 역할 interceptor 인터페이스 preHandle
//    여기서는 인증/인가에서 사용
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // false 안 주면 세션이 새로 생김
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            throw new BusinessException(CommonErrorCode.LOGIN_REQUIRED);
        }

        return true;
    }
}
