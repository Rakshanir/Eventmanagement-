package com.ksquare.frameflow.service;
import com.ksquare.frameflow.dto.request.LoginRequest;
import com.ksquare.frameflow.dto.response.LoginResponse;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthService { 

    LoginResponse login(
            LoginRequest request,
            HttpServletRequest servletRequest);

    void logout(
            HttpServletRequest request);
}