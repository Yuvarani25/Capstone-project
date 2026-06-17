package com.wipro.doconnectai.serviceimpl;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.doconnectai.dto.AnswerDTO;
import com.wipro.doconnectai.entity.Answer;
import com.wipro.doconnectai.repository.AnswerRepository;
import com.wipro.doconnectai.service.AnswerService;
 
@Service
public class AnswerServiceImpl implements AnswerService {
 
    @Autowired
    private AnswerRepository answerRepository;
 
    @Override
    public AnswerDTO addAnswer(AnswerDTO answerDTO) {
 
        Answer answer = new Answer();
 
        answer.setAnswerText(answerDTO.getAnswerText());
 
        Answer savedAnswer = answerRepository.save(answer);
 
        return convertToDTO(savedAnswer);
    }
 
    @Override
    public AnswerDTO getAnswerById(Long answerId) {
     
        Answer answer = answerRepository.findById(answerId).orElse(null);
     
        if (answer == null) {
            throw new RuntimeException("Answer not found with id: " + answerId);
        }
     
        AnswerDTO dto = new AnswerDTO();
        dto.setAnswerId(answer.getAnswerId());
        dto.setAnswerText(answer.getAnswerText());
     
        return dto;
    }
 
    @Override
    public List<AnswerDTO> getAllAnswers() {
 
        return answerRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
 
    @Override
    public AnswerDTO updateAnswer(Long answerId, AnswerDTO dto) {
     
        Answer answer = answerRepository.findById(answerId).orElse(null);
     
        if (answer == null) {
            throw new RuntimeException("Answer not found with id: " + answerId);
        }
     
        answer.setAnswerText(dto.getAnswerText());
     
        Answer updatedAnswer = answerRepository.save(answer);
     
        dto.setAnswerId(updatedAnswer.getAnswerId());
     
        return dto;
    }
     
    @Override
    public void deleteAnswer(Long answerId) {
 
        answerRepository.deleteById(answerId);
    }
 
    private AnswerDTO convertToDTO(Answer answer) {
 
        if(answer == null)
            return null;
 
        AnswerDTO dto = new AnswerDTO();
 
        dto.setAnswerId(answer.getAnswerId());
        dto.setAnswerText(answer.getAnswerText());
 
        return dto;
    }
}
 