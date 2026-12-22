package com.example.SpringFilters.configuration;

import com.example.SpringFilters.filter.DummyFilter;
import jakarta.servlet.Filter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FilterConfig{

    @Bean
    public FilterRegistrationBean<DummyFilter> getDummyFilter(){
        FilterRegistrationBean<DummyFilter> registrationBean =
                new FilterRegistrationBean<>();

        registrationBean.setFilter(new DummyFilter());
//        registrationBean.setOrder();

        //we can also use normal filter to match these but we need to ftech the uri and then match the string
        //means all starting with /api/....
        registrationBean.addUrlPatterns("/api/*", "/admin/*");

        return registrationBean;
    }


}
