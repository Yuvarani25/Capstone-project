package com.wipro.doconnectai.service;

import java.util.List;

import com.wipro.doconnectai.dto.LoginDTO;
import com.wipro.doconnectai.dto.UserDTO;
 
public interface UserService {
 
    UserDTO createUser(UserDTO userDTO);
 
    UserDTO getUserById(Long userid);
 
    List<UserDTO> getAllUsers();
 
    UserDTO updateUser(Long userid, UserDTO userDTO);
 
    void deleteUser(Long userid);
    
   String login(LoginDTO dto);
    
}