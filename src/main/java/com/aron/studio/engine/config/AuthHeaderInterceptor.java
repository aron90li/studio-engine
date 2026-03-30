package com.aron.studio.engine.config;

import com.aron.studio.engine.data.UserContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthHeaderInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String userId = request.getHeader("X-User-ID");
        String role = request.getHeader("X-Role");

        // 可选：做基础校验（防止伪造）
//        if (userId == null || userId.trim().isEmpty()) {
//            // 内部服务调用必须带 X-User-ID
//            throw new IllegalArgumentException("Missing X-User-ID header");
//        }

        UserContext.setUserId(userId);
        UserContext.setRole(role);

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // 请求结束，清理 ThreadLocal 防止内存泄漏
        UserContext.clear();
    }

}
