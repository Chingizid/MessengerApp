package com.somename.messenger1.messages;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
public class MessagesControl {
	
	private final MessageService messageService;

    public MessagesControl(MessageService messageService) {
        this.messageService = messageService;
    }

    @MessageMapping("/chat.send")
    public void sendMessage(@Payload MessagesDto chatMessage) {
        messageService.sendMessage(chatMessage);
    }
}
