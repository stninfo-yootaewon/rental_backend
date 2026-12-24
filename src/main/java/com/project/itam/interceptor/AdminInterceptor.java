package com.project.itam.interceptor;

import com.project.itam.config.BusinessException;
import com.project.itam.config.CommonErrorCode;
import com.project.itam.user.User;
import com.project.itam.user.UserMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

// 관리자 API(/api/admin/**) 접근 체크. LoginInterceptor 다음에 실행된다.
@Component
@RequiredArgsConstructor
public class AdminInterceptor implements HandlerInterceptor {

    private final UserMapper userMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        Long userId = (Long) request.getSession(false).getAttribute("userId");
        User user = userMapper.findById(userId);

        if (user == null || !"ACTIVE".equals(user.getStatusCd()) || !"ADMIN".equals(user.getRoleCd())) {
            throw new BusinessException(CommonErrorCode.ADMIN_ONLY);
        }

        return true;
    }
}
