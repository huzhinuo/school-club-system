package com.schoolclub.config;

import com.schoolclub.common.Constants;
import com.schoolclub.entity.User;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class PermissionInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (request.getMethod().equals("OPTIONS")) {
            return true;
        }
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute(Constants.SESSION_USER);
        
        if (user == null) {
            response.setStatus(401);
            return false;
        }

        // 检查是否访问管理路径
        String uri = request.getRequestURI();
        if (uri.startsWith("/api/admin")) {
            if (user.getRole() != 2) { // 2 是系统管理员
                response.setStatus(403);
                return false;
            }
        }
        
        return true;
    }
}
