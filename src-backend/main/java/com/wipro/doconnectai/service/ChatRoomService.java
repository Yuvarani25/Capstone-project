package com.wipro.doconnectai.service;



import java.util.List;

import com.wipro.doconnectai.dto.ChatRoomDTO;
 
public interface ChatRoomService {
 
    ChatRoomDTO createRoom(ChatRoomDTO dto);
    
    ChatRoomDTO getRoomById(Long roomId);
 
    List<ChatRoomDTO> getAllRooms();
    
    void deleteRoom(Long roomId);
}
 