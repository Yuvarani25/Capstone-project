package com.wipro.doconnectai.serviceimpltest;


 
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wipro.doconnectai.dto.UserDTO;
import com.wipro.doconnectai.entity.User;
import com.wipro.doconnectai.repository.UserRepository;
import com.wipro.doconnectai.serviceimpl.UserServiceImpl;
 
@ExtendWith(MockitoExtension.class)
public class UserServiceImplTest {
 
    @Mock
    private UserRepository userRepository;
 
    @InjectMocks
    private UserServiceImpl userService;
 
    @Test
    public void testGetUserById() {
 
        User user = new User();
        user.setUserId(1L);
        user.setUsername("John");
        user.setEmail("john@gmail.com");
        user.setRole("USER");
 
        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));
 
        UserDTO result = userService.getUserById(1L);
 
        assertEquals("John", result.getUsername());
    }
}