package com.wipro.doconnectai.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.doconnectai.dto.ChatRoomDTO;
import com.wipro.doconnectai.entity.ChatRoom;
import com.wipro.doconnectai.repository.ChatRoomRepository;
import com.wipro.doconnectai.service.ChatRoomService;
 
@Service
public class ChatRoomServiceImpl implements ChatRoomService {
 
    @Autowired
    private ChatRoomRepository chatRoomRepository;
 
    @Override
    public ChatRoomDTO createRoom(ChatRoomDTO dto) {
 
        ChatRoom room = new ChatRoom();
        room.setRoomName(dto.getRoomName());
 
        ChatRoom savedRoom = chatRoomRepository.save(room);
 
        ChatRoomDTO response = new ChatRoomDTO();
        response.setRoomId(savedRoom.getRoomId());
        response.setRoomName(savedRoom.getRoomName());
 
        return response;
    }
 
    @Override
    public ChatRoomDTO getRoomById(Long roomId) {
     
        ChatRoom room = chatRoomRepository.findById(roomId).orElse(null);
     
        if (room == null) {
            throw new RuntimeException("Chat Room not found with id: " + roomId);
        }
     
        ChatRoomDTO dto = new ChatRoomDTO();
        dto.setRoomId(room.getRoomId());
        dto.setRoomName(room.getRoomName());
     
        return dto;
    }
 
    @Override
    public List<ChatRoomDTO> getAllRooms() {
 
        List<ChatRoomDTO> list = new ArrayList<>();
 
        for (ChatRoom room : chatRoomRepository.findAll()) {
 
            ChatRoomDTO dto = new ChatRoomDTO();
            dto.setRoomId(room.getRoomId());
            dto.setRoomName(room.getRoomName());
 
            list.add(dto);
        }
 
        return list;
    }
 
    @Override
    public void deleteRoom(Long roomId) {
 
        chatRoomRepository.deleteById(roomId);
    }
}