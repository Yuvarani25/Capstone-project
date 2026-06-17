package com.wipro.doconnectai.serviceimpltest;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.wipro.doconnectai.dto.AnswerDTO;
import com.wipro.doconnectai.entity.Answer;
import com.wipro.doconnectai.repository.AnswerRepository;
import com.wipro.doconnectai.serviceimpl.AnswerServiceImpl;
 
@ExtendWith(MockitoExtension.class)
public class AnswerServiceImplTest {
 
    @Mock
    private AnswerRepository answerRepository;
 
    @InjectMocks
    private AnswerServiceImpl answerService;
 
    @Test
    public void testGetAnswerById() {
 
        Answer answer = new Answer();
        answer.setAnswerId(1L);
        answer.setAnswerText("JWT");
 
        when(answerRepository.findById(1L))
                .thenReturn(Optional.of(answer));
 
        AnswerDTO result = answerService.getAnswerById(1L);
 
        assertEquals("JWT", result.getAnswerText());
    }
}