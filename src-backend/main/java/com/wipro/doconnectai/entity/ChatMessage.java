package com.wipro.doconnectai.entity;
 
import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="chat_messages")
public class ChatMessage {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long messageId;
 
    private String message;
    
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "room_id")
    private Long roomId;
 
  
}