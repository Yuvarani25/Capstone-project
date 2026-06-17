package com.wipro.doconnectai.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.doconnectai.dto.ChatMessageDTO;
import com.wipro.doconnectai.entity.ChatMessage;
import com.wipro.doconnectai.repository.ChatMessageRepository;
import com.wipro.doconnectai.service.ChatMessageService;
 
@Service
public class ChatMessageServiceImpl implements ChatMessageService {
 
    @Autowired
    private ChatMessageRepository chatMessageRepository;
 
    @Override
    public ChatMessageDTO sendMessage(ChatMessageDTO dto) {

        ChatMessage message = new ChatMessage();

        message.setMessage(dto.getMessage());
        message.setUserId(dto.getUserId());   // ✅ FIX
        message.setRoomId(dto.getRoomId());   // ✅ FIX

        ChatMessage saved =  chatMessageRepository.save(message);

        ChatMessageDTO response = new ChatMessageDTO();
        response.setMessageId(saved.getMessageId());
        response.setMessage(saved.getMessage());
        response.setUserId(saved.getUserId());
        response.setRoomId(saved.getRoomId());

        return response;
    }
    @Override
    public List<ChatMessageDTO> getMessagesByRoom(Long roomId) {
 
        return new ArrayList<>();
    }
 
    @Override
    public List<ChatMessageDTO> getAllMessages() {
 
        List<ChatMessageDTO> list = new ArrayList<>();
 
        for (ChatMessage message : chatMessageRepository.findAll()) {
 
            ChatMessageDTO dto = new ChatMessageDTO();
            dto.setMessageId(message.getMessageId());
            dto.setMessage(message.getMessage());
 
            list.add(dto);
        }
 
        return list;
    }
 
    @Override
    public ChatMessageDTO getMessageById(Long messageId) {
     
        ChatMessage message = chatMessageRepository.findById(messageId).orElse(null);
     
        if (message == null) {
            throw new RuntimeException("Message not found with id: " + messageId);
        }
     
        ChatMessageDTO dto = new ChatMessageDTO();
        dto.setMessageId(message.getMessageId());
        dto.setMessage(message.getMessage());
     
        return dto;
    }
    @Override
    public void deleteMessage(Long messageId) {
 
        chatMessageRepository.deleteById(messageId);
    }
}