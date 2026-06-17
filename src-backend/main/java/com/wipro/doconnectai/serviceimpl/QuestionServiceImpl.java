package com.wipro.doconnectai.serviceimpl;
 
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.doconnectai.dto.QuestionDTO;
import com.wipro.doconnectai.entity.Question;
import com.wipro.doconnectai.entity.User;
import com.wipro.doconnectai.repository.QuestionRepository;
import com.wipro.doconnectai.repository.UserRepository;
import com.wipro.doconnectai.service.QuestionService;
 
@Service
public class QuestionServiceImpl implements QuestionService {
 
    @Autowired
    private QuestionRepository questionRepository;
 
    @Autowired
    private UserRepository userRepository;
    
 
    @Override
    public QuestionDTO createQuestion(QuestionDTO dto) {
 
        Question question = new Question();
        question.setTitle(dto.getTitle());
        question.setDescription(dto.getDescription());
        question.setTags(dto.getTags());
 
        User user = userRepository.findById(dto.getUserId()).orElse(null);
        question.setUser(user);
 
        Question savedQuestion = questionRepository.save(question);
 
        QuestionDTO response = new QuestionDTO();
        response.setQuestionId(savedQuestion.getQuestionId());
        response.setTitle(savedQuestion.getTitle());
        response.setDescription(savedQuestion.getDescription());
        response.setTags(savedQuestion.getTags());
 
        if (savedQuestion.getUser() != null) {
            response.setUserId(savedQuestion.getUser().getUserId());
        }
 
        return response;
    }
  

      

 
    @Override
    public QuestionDTO getQuestionById(Long id) {
     
        Question question = questionRepository.findById(id).orElse(null);
     
        if (question == null) {
            throw new RuntimeException("Question not found with id: " + id);
        }
     
        QuestionDTO dto = new QuestionDTO();
        dto.setQuestionId(question.getQuestionId());
        dto.setTitle(question.getTitle());
        dto.setDescription(question.getDescription());
        dto.setTags(question.getTags());
     
        return dto;
    }
 
    @Override
    public List<QuestionDTO> getAllQuestions() {
 
        List<QuestionDTO> list = new ArrayList<>();
 
        for (Question question : questionRepository.findAll()) {
 
            QuestionDTO dto = new QuestionDTO();
            dto.setQuestionId(question.getQuestionId());
            dto.setTitle(question.getTitle());
            dto.setDescription(question.getDescription());
            dto.setTags(question.getTags());
 
            if (question.getUser() != null) {
                dto.setUserId(question.getUser().getUserId());
            }
 
            list.add(dto);
        }
 
        return list;
    }
 
    @Override
    public QuestionDTO updateQuestion(Long id, QuestionDTO dto) {
     
        Question question = questionRepository.findById(id).orElse(null);
     
        if (question == null) {
            throw new RuntimeException("Question not found with id: " + id);
        }
     
        question.setTitle(dto.getTitle());
        question.setDescription(dto.getDescription());
        question.setTags(dto.getTags());
     
        Question updatedQuestion = questionRepository.save(question);
     
        dto.setQuestionId(updatedQuestion.getQuestionId());
     
        return dto;
    }
    @Override
    public void deleteQuestion(Long id) {
 
        questionRepository.deleteById(id);
    }
}