package com.wipro.doconnectai.dto;

import lombok.Data;

@Data
public class AnswerDTO {
 
    private Long answerId;
    private String answerText;
    private Long questionId;
    private Long userId;
}