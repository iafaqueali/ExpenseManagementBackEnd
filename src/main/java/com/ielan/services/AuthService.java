//package com.ielan.services;
//
//import com.ielan.entities.Users;
//import com.ielan.repositories.UsersRepository;
//import com.ielan.utility.JwtUtil;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//public class AuthService {
//    private final UsersRepository userRepository;
//    private final JwtUtil jwtUtil;
//    private final BCryptPasswordEncoder passwordEncoder;
//
//    public AuthService(UsersRepository userRepository, JwtUtil jwtUtil) {
//        this.userRepository = userRepository;
//        this.jwtUtil = jwtUtil;
//        this.passwordEncoder = new BCryptPasswordEncoder();
//    }
//
//    public String signup(Users user) {
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        userRepository.save(user);
//        return "User registered successfully!";
//    }
//
//    public String login(String email, String password) {
//        Users user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//        if (!passwordEncoder.matches(password, user.getPassword())) {
//            throw new RuntimeException("Invalid credentials");
//        }
//        return jwtUtil.generateToken(email);
//    }
//}
//
