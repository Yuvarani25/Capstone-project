package com.wipro.doconnectai.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.doconnectai.dto.ChatMessageDTO;
import com.wipro.doconnectai.service.ChatMessageService;

@RestController
@RequestMapping("/messages")
public class ChatMessageController {
 
    @Autowired
    private ChatMessageService service;
 
    @PostMapping("/add")
    public ChatMessageDTO sendMessage(@RequestBody ChatMessageDTO dto) {
        return service.sendMessage(dto);
    }
 
    @GetMapping("/room/{roomId}")
    public List<ChatMessageDTO> getMessagesByRoom(
            @PathVariable Long roomId) {
        return service.getMessagesByRoom(roomId);
    }
}