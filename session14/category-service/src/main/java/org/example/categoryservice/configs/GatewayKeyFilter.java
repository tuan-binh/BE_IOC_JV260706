package org.example.categoryservice.configs;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class GatewayKeyFilter extends OncePerRequestFilter {

    @Value("${security.jwt.key-protected}")
    private String keyProtected;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 1. lấy được key gửi từ gateway
        String suppliedKey = request.getHeader("X-Key-Protected");

        if(keyProtected.isBlank() || !keyProtected.equals(suppliedKey)){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401
            return;
        }

        // tiếp tục đến filter tiếp theo nếu không có thì là đến controller
        filterChain.doFilter(request,response);
    }
}
