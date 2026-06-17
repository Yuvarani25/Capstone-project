package com.wipro.doconnectai.dto;

import lombok.Data;

@Data
public class QuestionDTO {
 
    private Long questionId;
    private String title;
    private String description;
    private String tags;
    private Long userId;
}