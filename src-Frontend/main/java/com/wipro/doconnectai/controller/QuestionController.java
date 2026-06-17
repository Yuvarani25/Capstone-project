package com.wipro.doconnectai.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.doconnectai.dto.QuestionDTO;
import com.wipro.doconnectai.service.QuestionService;


@RestController
@RequestMapping("/questions")
public class QuestionController {
 
    @Autowired
    private QuestionService service;
 
    @PostMapping("/add")
    public QuestionDTO createQuestion(@RequestBody QuestionDTO dto) {
        return service.createQuestion(dto);
    }
 
    @GetMapping("/getall")
    public List<QuestionDTO> getAllQuestions() {
        return service.getAllQuestions();
    }
 
    @GetMapping("/get/{id}")
    public QuestionDTO getQuestionById(@PathVariable Long id) {
        return service.getQuestionById(id);
    }
 
    @PutMapping("/update/{id}")
    public QuestionDTO updateQuestion(@PathVariable Long id,
                                      @RequestBody QuestionDTO dto) {
        return service.updateQuestion(id, dto);
    }
 
    @DeleteMapping("/delete/{id}")
    public String deleteQuestion(@PathVariable Long id) {
        service.deleteQuestion(id);
        return "Question Deleted Successfully";
    }
}