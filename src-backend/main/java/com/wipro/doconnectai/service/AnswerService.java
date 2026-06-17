package com.wipro.doconnectai.service;

import java.util.List;

import com.wipro.doconnectai.dto.AnswerDTO;
 
public interface AnswerService {
 
    AnswerDTO addAnswer(AnswerDTO dto);
 
    AnswerDTO getAnswerById(Long id);
    
    AnswerDTO updateAnswer(Long answerId,AnswerDTO answerDTO);
 
    List<AnswerDTO> getAllAnswers();
 
    void deleteAnswer(Long id);
}