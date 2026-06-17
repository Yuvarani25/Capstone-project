package com.wipro.doconnectai.serviceimpltest;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wipro.doconnectai.dto.ChatMessageDTO;
import com.wipro.doconnectai.entity.ChatMessage;
import com.wipro.doconnectai.repository.ChatMessageRepository;
import com.wipro.doconnectai.serviceimpl.ChatMessageServiceImpl;
 
@ExtendWith(MockitoExtension.class)
public class ChatMessageServiceImplTest {
 
    @Mock
    private ChatMessageRepository chatMessageRepository;
 
    @InjectMocks
    private ChatMessageServiceImpl chatMessageService;
 
    @Test
    public void testGetMessageById() {
 
        ChatMessage message = new ChatMessage();
        message.setMessageId(1L);
        message.setMessage("Hello");
 
        when(chatMessageRepository.findById(1L))
                .thenReturn(Optional.of(message));
 
        ChatMessageDTO result = chatMessageService.getMessageById(1L);
 
        assertEquals("Hello", result.getMessage());
    }
}