package com.wipro.doconnectai.service;

import java.util.List;

import com.wipro.doconnectai.dto.QuestionDTO;
 
public interface QuestionService {
 
    QuestionDTO createQuestion(QuestionDTO dto);
 
    QuestionDTO getQuestionById(Long id);
 
    List<QuestionDTO> getAllQuestions();
 
    QuestionDTO updateQuestion(Long id, QuestionDTO dto);
 
    void deleteQuestion(Long id);
}