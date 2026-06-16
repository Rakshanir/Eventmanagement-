package com.ksquare.frameflow.service.impl;

import com.ksquare.frameflow.dto.request.LoginRequest;
import com.ksquare.frameflow.dto.response.LoginResponse;
import com.ksquare.frameflow.exception.UnauthorizedException;
import com.ksquare.frameflow.entity.User;
import com.ksquare.frameflow.repository.UserRepository;
import com.ksquare.frameflow.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public LoginResponse login(
            LoginRequest request,
            HttpServletRequest servletRequest) {

        User user =
                userRepository
                .findByUserNameAndPassword(
                        request.getUserName(),
                        request.getPassword())
                .orElseThrow(
                        () -> new UnauthorizedException(
                                "Invalid credentials"));

        HttpSession session =
                servletRequest.getSession(true);

        session.setAttribute(
                "USER_ID",
                user.getUserId());

        session.setAttribute(
                "USERNAME",
                user.getUserName());

        session.setAttribute(
                "ROLE",
                user.getRole());

        LoginResponse response =
                new LoginResponse();

        response.setUserId(
                user.getUserId());

        response.setUserName(
                user.getUserName());

        response.setRole(
                user.getRole());

        response.setMessage(
                "Login Successful");

        return response;
    }

    @Override
    public void logout(
            HttpServletRequest request) {

        HttpSession session =
                request.getSession(false);

        if (session != null) {
            session.invalidate();
        }
    }
}