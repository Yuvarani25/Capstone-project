package com.wipro.doconnectai.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.doconnectai.dto.ChatRoomDTO;
import com.wipro.doconnectai.service.ChatRoomService;

@RestController
@RequestMapping("/chatrooms")
public class ChatRoomController {
 
    @Autowired
    private ChatRoomService service;
 
    @PostMapping("/add")
    public ChatRoomDTO createRoom(@RequestBody ChatRoomDTO dto) {
        return service.createRoom(dto);
    }
 
    @GetMapping("/getall")
    public List<ChatRoomDTO> getAllRooms() {
        return service.getAllRooms();
    }
}