package com.wipro.doconnectai.dto;

import lombok.Data;

@Data
public class UserDTO {

    private Long userId;
    private String username;
    private String email;
    private String password;  
    private String role;
}