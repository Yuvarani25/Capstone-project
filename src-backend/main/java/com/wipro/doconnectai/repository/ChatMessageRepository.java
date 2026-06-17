package com.wipro.doconnectai.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.doconnectai.entity.ChatMessage;
 
@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
	
}