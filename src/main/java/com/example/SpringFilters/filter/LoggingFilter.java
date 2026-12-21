package com.example.SpringFilters.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Component
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest httpServletRequest =
                (HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse =
                (HttpServletResponse) servletResponse;

        String requestId = UUID.randomUUID().toString();

        httpServletResponse.setHeader("X-Request-ID", requestId);

        //request
        System.out.println("request : " +
                httpServletRequest.getMethod() +
                httpServletRequest.getRequestURI());

        filterChain.doFilter(servletRequest, servletResponse);

        //response
        System.out.println(httpServletResponse.getStatus());

    }
}
