package com.wipro.doconnectai.entity;

import jakarta.persistence.*;
import lombok.*;
 
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="questions")
public class Question {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questionId;
 
    private String title;
 
    private String description;
 
    private String tags;
 
    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
}
 