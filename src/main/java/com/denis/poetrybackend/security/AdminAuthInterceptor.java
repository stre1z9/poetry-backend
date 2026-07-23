package com.denis.poetrybackend.security;


import com.denis.poetrybackend.util.AdminProperties;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


@Component
public class AdminAuthInterceptor implements HandlerInterceptor {


    private final AdminProperties admin;


    public AdminAuthInterceptor(AdminProperties admin) {

        this.admin = admin;

    }


    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ) {


        if(request.getMethod().equals("OPTIONS")) {

            return true;

        }


        String auth = request.getHeader("Authorization");


        if(
                auth == null ||
                        !auth.equals("Bearer " + admin.getToken())
        ){

            response.setStatus(
                    HttpServletResponse.SC_UNAUTHORIZED
            );

            return false;

        }


        return true;
    }
}