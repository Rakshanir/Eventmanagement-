package com.ksquare.frameflow.controller;
import com.ksquare.frameflow.dto.request.LoginRequest;
import com.ksquare.frameflow.dto.response.LoginResponse;
import com.ksquare.frameflow.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse>
    login(
            @RequestBody LoginRequest request,
            HttpServletRequest servletRequest) {

        return ResponseEntity.ok(
                authService.login(
                        request,
                        servletRequest));
    }

    @PostMapping("/logout")
    public ResponseEntity<String>
    logout(
            HttpServletRequest request) {

        authService.logout(request);

        return ResponseEntity.ok(
                "Logged out successfully");
    }
}