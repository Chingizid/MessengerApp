package com.somename.messenger1.messages;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MessageRepo extends JpaRepository <Messages, Integer>{
	@Query("SELECT m FROM Messages m WHERE m.conversations.id = :chatId ORDER BY m.id")
    List<Messages> findByChatId(@Param("chatId") int chatId);
	List<Messages> findByConversations_IdOrderByConversations_IdAsc(int conversationId);
	
	Optional<Messages> findTopByConversationsIdOrderBySentAtDesc(int conversationId);
}
