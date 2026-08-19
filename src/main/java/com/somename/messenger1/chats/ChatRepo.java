package com.somename.messenger1.chats;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ChatRepo extends JpaRepository<Conversations, Integer>{
	@Query("SELECT c FROM Conversations c WHERE c.user1.id = :userId OR c.user2.id = :userId")
    List<Conversations> findAllChatsByUserId(@Param("userId") int userId);
	
	@Query("SELECT c FROM Conversations c WHERE (c.user1.id = :id1 AND c.user2.id = :id2) OR (c.user1.id = :id2 AND c.user2.id = :id1)")
	Conversations findByUserIds(@Param("id1") int id1, @Param("id2") int id2);
}
