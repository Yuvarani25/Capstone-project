package com.wipro.doconnectai.entity;


import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="chat_rooms")
public class ChatRoom {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roomId;
 
    private String roomName;
}
 
