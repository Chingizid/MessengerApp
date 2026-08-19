package com.somename.messenger1.messages;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MessageHistoryControl {
	private final MessageRepo messagesRepository;

    public MessageHistoryControl(MessageRepo messagesRepository) {
        this.messagesRepository = messagesRepository;
    }

    @GetMapping("/chat/{chatId}/messages")
    public List<MessagesDto> getChatMessages(@PathVariable int chatId) {
    	List<Messages> messages = messagesRepository.findByConversations_IdOrderByConversations_IdAsc(chatId);
        return messages.stream().map(message -> new MessagesDto(
        		message.getId(),
        		message.getMess(),
        		message.getConv().getId(),
        		message.getSender().getUser(),
        		null,
        		message.getSentAt()))
        		.collect(Collectors.toList());
    }
}
