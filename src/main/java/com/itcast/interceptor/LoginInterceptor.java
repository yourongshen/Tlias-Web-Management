package com.itcast.interceptor;

import com.itcast.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("token");
        //校验JWT令牌
        if (token != null) {
            try {
                Claims claims = JwtUtils.parseToken(token);
                return true;
            } catch (Exception e) {
                //令牌校验失败
            }
        }
        //未登录，返回401
        response.setStatus(401);
        return false;
    }
}
