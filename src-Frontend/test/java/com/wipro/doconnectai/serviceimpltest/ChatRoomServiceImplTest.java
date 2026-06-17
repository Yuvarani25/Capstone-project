package com.wipro.doconnectai.serviceimpltest;



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wipro.doconnectai.dto.ChatRoomDTO;
import com.wipro.doconnectai.entity.ChatRoom;
import com.wipro.doconnectai.repository.ChatRoomRepository;
import com.wipro.doconnectai.serviceimpl.ChatRoomServiceImpl;
 
@ExtendWith(MockitoExtension.class)
public class ChatRoomServiceImplTest {
 
    @Mock
    private ChatRoomRepository chatRoomRepository;
 
    @InjectMocks
    private ChatRoomServiceImpl chatRoomService;
 
    @Test
    public void testGetRoomById() {
 
        ChatRoom room = new ChatRoom();
        room.setRoomId(1L);
        room.setRoomName("General");
 
        when(chatRoomRepository.findById(1L))
                .thenReturn(Optional.of(room));
 
        ChatRoomDTO result = chatRoomService.getRoomById(1L);
 
        assertEquals("General", result.getRoomName());
    }
}
