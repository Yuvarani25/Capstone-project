package com.wipro.doconnectai.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.doconnectai.dto.LoginDTO;
import com.wipro.doconnectai.dto.UserDTO;
import com.wipro.doconnectai.service.UserService;


@RestController
@RequestMapping("/users")
public class UserController {
 
    @Autowired
    private UserService service;
    
    @PostMapping("/login")
    public String login(@RequestBody LoginDTO dto) {
        return service.login(dto);
    }
   
 
    @PostMapping("/add")
    public UserDTO createUser(@RequestBody UserDTO dto) {
        return service.createUser(dto);
    }
 
    @GetMapping("/getall")
    public List<UserDTO> getAllUsers() {
        return service.getAllUsers();
    }
 
    @GetMapping("/get/{id}")
    public UserDTO getUserById(@PathVariable Long id) {
        return service.getUserById(id);
    }
 
    @PutMapping("/update/{id}")
    public UserDTO updateUser(@PathVariable Long id,
                              @RequestBody UserDTO dto) {
        return service.updateUser(id, dto);
    }
 
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return "User Deleted Successfully";
    }
}