//package com.ielan.controllers;
//
//import com.ielan.entities.Users;
//import com.ielan.services.AuthService;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/auth")
//public class AuthController {
//    private final AuthService authService;
//
//    public AuthController(AuthService authService) {
//        this.authService = authService;
//    }
//
//    @PostMapping("/signup")
//    public String signup(@RequestBody Users user) {
//        return authService.signup(user);
//    }
//
//    @PostMapping("/login")
//    public String login(@RequestBody Users user) {
//        return authService.login(user.getEmail(), user.getPassword());
//    }
//}
