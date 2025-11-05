package com.example.demo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class RequestInterceptor implements HandlerInterceptor {

    // Ghi nhận thời gian bắt đầu xử lý request
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        long startTime = System.currentTimeMillis();
        request.setAttribute("startTime", startTime);

        // Kiểm tra quyền truy cập
        String uri = request.getRequestURI();
        boolean loggedIn = request.getSession().getAttribute("user") != null;

        // Nếu chưa login mà cố vào /home → redirect về /login
        if (!loggedIn && uri.startsWith("/home")) {
            response.sendRedirect("/login");
            return false;
        }

        return true;
    }

    // Ghi lại thời gian xử lý sau khi xong
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) throws Exception {
        long startTime = (Long) request.getAttribute("startTime");
        long endTime = System.currentTimeMillis();
        System.out.println("Request URL: " + request.getRequestURI());
        System.out.println("Thời gian xử lý: " + (endTime - startTime) + " ms");
    }
}
