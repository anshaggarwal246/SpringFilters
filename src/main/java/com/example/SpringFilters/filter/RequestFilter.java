package com.example.SpringFilters.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.Buffer;

//@Component
public class RequestFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {


        //in request it is not preferred to modify the headers, endpoints or what type of reqest is given to you
        //but still we can modify it through wrapper

        //create a class extendin HttpServletRequestWrapper and override the get methods there over

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;

//        the main thing is data is streams the tomat doesnt store
//        it just flows once you read the whole it is gone
        //or else we can use wrapper to read the data and then pass on the original stream

        //i can read thorugh byte of streams as did prev
        BufferedReader reader = httpServletRequest.getReader();

        //to modify the original string over and over again
        StringBuilder stringBuilder = new StringBuilder();

        String line = reader.readLine();
        while (line != null)
        {
            stringBuilder.append(line);
            line = reader.readLine();
        }
        System.out.println(stringBuilder);

        filterChain.doFilter(servletRequest, servletResponse);
    }
}
