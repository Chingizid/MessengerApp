package com.somename.messenger1.chats;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/chats")
public class UserChatsControl {
	
private final LoadChatService loadChat;
private final LoadChatService createChat;
	
	@Autowired
	public UserChatsControl(LoadChatService loadChat, LoadChatService createChat) {
		this.createChat = createChat;
		this.loadChat = loadChat;
	}
	
	@GetMapping
	public List<ConverDto> getChatAsJson(){
		return loadChat.loadChat();
	}
	
	@PostMapping
	public ResponseEntity<?> postNewChat(@RequestBody Map<String, Integer> companion){
		return createChat.createChat(companion);
	}
}
