package com.somename.messenger1.chats;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.somename.messenger1.messages.MessageRepo;
import com.somename.messenger1.messages.Messages;
import com.somename.messenger1.users.UserRepo;
import com.somename.messenger1.users.Users;

@Service
public class LoadChatService {

	@Autowired
	private ChatRepo chatRepo;
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private MessageRepo messageRepo;
	
	public List<ConverDto> loadChat() {
		 Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		 String login = auth.getName();
	     if (login != null) {
	        int userId = userRepo.findIdByUser(login);
	        List<Conversations> chats = chatRepo.findAllChatsByUserId(userId);
	        return chats.stream()
	                .map(chat -> {
	                	String lastMsg = messageRepo.findTopByConversationsIdOrderBySentAtDesc(chat.getId())
	                            .map(Messages::getMess)
	                            .orElse(null);
	                    
	                    return ConverDto.fromEntity(chat, userId, lastMsg);
	                })
	                .collect(Collectors.toList());
	     }
	     return Collections.emptyList();
	}
	
	public ResponseEntity<ConverDto> createChat(Map<String, Integer> request) {
	    Integer companionId = request.get("companionId");
	    if (companionId == null) {
	        return ResponseEntity.badRequest().build();
	    }

	    String login = SecurityContextHolder.getContext().getAuthentication().getName();
	    Users user1 = userRepo.findByUser(login);
	    Users user2 = userRepo.findUserById(companionId);

	    if (user1 == null || user2 == null) {
	        return ResponseEntity.badRequest().build();
	    }

	    Conversations existing = chatRepo.findByUserIds(user1.getId(), user2.getId());
	    if (existing != null) {
	        return ResponseEntity.ok(ConverDto.fromEntity(existing, user1.getId(), null));
	    }

	    Conversations newConv = new Conversations();
	    newConv.setUser1(user1);
	    newConv.setUser2(user2);
	    chatRepo.save(newConv);

	    return ResponseEntity.ok(ConverDto.fromEntity(newConv, user1.getId(), null));
	}
}
