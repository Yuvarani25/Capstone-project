package com.wipro.doconnectai.entity;


import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="answers")
public class Answer {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long answerId;
 
    private String answerText;
 
    @ManyToOne
    @JoinColumn(name="question_id")
    private Question question;
 
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
}
 