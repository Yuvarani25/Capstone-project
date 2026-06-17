package com.wipro.doconnectai.serviceimpltest;



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wipro.doconnectai.dto.QuestionDTO;
import com.wipro.doconnectai.entity.Question;
import com.wipro.doconnectai.repository.QuestionRepository;
import com.wipro.doconnectai.serviceimpl.QuestionServiceImpl;
 
@ExtendWith(MockitoExtension.class)
public class QuestionServiceImplTest {
 
    @Mock
    private QuestionRepository questionRepository;
 
    @InjectMocks
    private QuestionServiceImpl questionService;
 
    @Test
    public void testGetQuestionById() {
 
        Question question = new Question();
        question.setQuestionId(1L);
        question.setTitle("Spring Boot");
 
        when(questionRepository.findById(1L))
                .thenReturn(Optional.of(question));
 
        QuestionDTO result = questionService.getQuestionById(1L);
 
        assertEquals("Spring Boot", result.getTitle());
    }
}
 