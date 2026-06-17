package com.wipro.doconnectai.service;

import java.util.List;

import com.wipro.doconnectai.dto.ChatMessageDTO;
 
public interface ChatMessageService {
 
    ChatMessageDTO sendMessage(ChatMessageDTO dto);
 
    List<ChatMessageDTO> getMessagesByRoom(Long roomId);
    
    List<ChatMessageDTO> getAllMessages();
    
    ChatMessageDTO getMessageById(Long messageId);
    
    void deleteMessage(Long messageId);
}