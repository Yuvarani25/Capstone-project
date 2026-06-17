package com.wipro.doconnectai.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.doconnectai.dto.AnswerDTO;
import com.wipro.doconnectai.service.AnswerService;

@RestController
@RequestMapping("/answers")
public class AnswerController {
 
    @Autowired
    private AnswerService service;
 
    @PostMapping("/add")
    public AnswerDTO addAnswer(@RequestBody AnswerDTO dto) {
        return service.addAnswer(dto);
    }
 
    @GetMapping("/getall")
    public List<AnswerDTO> getAllAnswers() {
        return service.getAllAnswers();
    }
 
    @GetMapping("/get/{id}")
    public AnswerDTO getAnswerById(@PathVariable Long id) {
        return service.getAnswerById(id);
    }
 
    @DeleteMapping("/delete/{id}")
    public String deleteAnswer(@PathVariable Long id) {
        service.deleteAnswer(id);
        return "Answer Deleted Successfully";
    }
}