package com.wipro.doconnectai.dto;

import lombok.Data;

@Data
public class ChatMessageDTO {
 
    private Long messageId;
    private String message;
    private Long userId;
    private Long roomId;
}