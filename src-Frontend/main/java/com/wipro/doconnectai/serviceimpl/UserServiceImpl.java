package com.wipro.doconnectai.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.doconnectai.dto.LoginDTO;
import com.wipro.doconnectai.dto.UserDTO;
import com.wipro.doconnectai.entity.User;
import com.wipro.doconnectai.repository.UserRepository;
import com.wipro.doconnectai.security.JwtUtil;
import com.wipro.doconnectai.service.UserService;
 
@Service

public class UserServiceImpl implements UserService {
 
    @Autowired
    private UserRepository userRepository;
     @Autowired
        private JwtUtil jwtUtil;
     @Override
     public String login(LoginDTO dto) {

         User user = userRepository.findByEmail(dto.getEmail())
             .orElseThrow(() -> new RuntimeException("User not found"));

         if (!user.getPassword().equals(dto.getPassword())) {
             throw new RuntimeException("Invalid credentials");
         }

         return jwtUtil.generateToken(user.getEmail());
     }
 
  
     @Override
     public UserDTO createUser(UserDTO dto) {

         User user = new User();
         user.setUsername(dto.getUsername());
         user.setEmail(dto.getEmail());
         user.setPassword(dto.getPassword()); 
         user.setRole("USER");

         User saved = userRepository.save(user);

         dto.setUserId(saved.getUserId());
         return dto;
     }
 
    @Override
    public UserDTO getUserById(Long userId) {
     
        User user = userRepository.findById(userId).orElse(null);
     
        if (user == null) {
            throw new RuntimeException("User not found with id: " + userId);
        }
     
        UserDTO dto = new UserDTO();
        dto.setUserId(user.getUserId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
     
        return dto;
    }
 
    @Override
    public List<UserDTO> getAllUsers() {
 
        List<UserDTO> list = new ArrayList<>();
 
        for (User user : userRepository.findAll()) {
 
            UserDTO dto = new UserDTO();
            dto.setUserId(user.getUserId());
            dto.setUsername(user.getUsername());
            dto.setEmail(user.getEmail());
            dto.setRole(user.getRole());
 
            list.add(dto);
        }
 
        return list;
    }
 
    @Override
    public UserDTO updateUser(Long userId, UserDTO dto) {
     
        User user = userRepository.findById(userId).orElse(null);
     
        if (user == null) {
            throw new RuntimeException("User not found with id: " + userId);
        }
     
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
     
        User updatedUser = userRepository.save(user);
     
        dto.setUserId(updatedUser.getUserId());
     
        return dto;
    }
 
    @Override
    public void deleteUser(Long userId) {
 
        userRepository.deleteById(userId);
    }
}