package com.teampulse.hr_app.auth;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @GetMapping("/test")
    public String test() {
        return "Controller is working!";
    }

    @PostMapping("/register")
    public Employee register(@RequestBody Employee employee)
    {
        return authService.registerEmployee(employee);
    }
    
    @PostMapping("/login")
    public String login(@RequestBody Employee loginRequest)
    {
        return authService.Login(loginRequest.getEmail(), loginRequest.getPassword());
    }
}
