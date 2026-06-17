package com.wipro.doconnectai.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.doconnectai.entity.User;
import com.wipro.doconnectai.repository.UserRepository;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/users")
    public List<String> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(User::getEmail)
                .filter(email -> email != null && !email.isBlank()) // ✅ FIX
                .collect(Collectors.toList());
    }
    
}