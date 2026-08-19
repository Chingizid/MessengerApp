package com.somename.messenger1.messages;

import java.time.LocalDateTime;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.somename.messenger1.chats.ChatRepo;
import com.somename.messenger1.chats.Conversations;
import com.somename.messenger1.users.UserRepo;
import com.somename.messenger1.users.Users;

@Service
public class MessageService {

    private final SimpMessagingTemplate messagingTemplate;
    private final MessageRepo messagesRepository;
    private final UserRepo usersRepository;
    private final ChatRepo conversationsRepository;

    public MessageService(
            SimpMessagingTemplate messagingTemplate,
            MessageRepo messagesRepository,
            UserRepo usersRepository,
            ChatRepo conversationsRepository) {
        this.messagingTemplate = messagingTemplate;
        this.messagesRepository = messagesRepository;
        this.usersRepository = usersRepository;
        this.conversationsRepository = conversationsRepository;
    }

    public MessagesDto sendMessage(MessagesDto chatMessage) {
        Users sender = usersRepository.findByUser(chatMessage.getSender());
        if (sender == null) {
        	 throw new RuntimeException("Пользователь не найден: " + chatMessage.getSender());
        }
        
        Conversations conversation = conversationsRepository.findById(chatMessage.getConversationId())
                .orElseThrow(() -> new RuntimeException("Чат не найден: " + chatMessage.getConversationId()));

        Messages message = new Messages();
        message.setMessage(chatMessage.getContent());
        message.setSender(sender);
        message.setConversation(conversation);
        message.setSentAt(LocalDateTime.now());
        Messages savedMessage = messagesRepository.save(message);
        chatMessage.setSentAt(savedMessage.getSentAt());
        messagingTemplate.convertAndSend(
                "/topic/chat." + chatMessage.getConversationId(),
                chatMessage
        );

        return chatMessage;
    }
}
