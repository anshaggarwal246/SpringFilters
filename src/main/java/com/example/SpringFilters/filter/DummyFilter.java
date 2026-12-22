package com.example.SpringFilters.filter;

import jakarta.servlet.*;

import java.io.IOException;

public class DummyFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("dummy");
        filterChain.doFilter(servletRequest, servletResponse);
    }
}
