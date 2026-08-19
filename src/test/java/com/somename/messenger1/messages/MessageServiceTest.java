package com.somename.messenger1.messages;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import com.somename.messenger1.chats.ChatRepo;
import com.somename.messenger1.chats.Conversations;
import com.somename.messenger1.users.UserRepo;
import com.somename.messenger1.users.Users;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MessageServiceTest {

    @Mock private SimpMessagingTemplate messagingTemplate;
    @Mock private MessageRepo messagesRepository;
    @Mock private UserRepo usersRepository;
    @Mock private ChatRepo conversationsRepository;

    @InjectMocks private MessageService messageService;

    @Test
    void sendMessage_success() {
        MessagesDto dto = new MessagesDto();
        dto.setSender("kkk");
        dto.setContent("всё видно");
        dto.setConversationId(4);

        Users user = new Users();
        user.setUser("kkk");

        Conversations chat = new Conversations();

        Messages savedMsg = new Messages();
        savedMsg.setMessage("всё видно");
        savedMsg.setSentAt(LocalDateTime.now());

        when(usersRepository.findByUser("kkk")).thenReturn(user);
        when(conversationsRepository.findById(4)).thenReturn(Optional.of(chat));
        when(messagesRepository.save(any(Messages.class))).thenReturn(savedMsg);

        MessagesDto result = messageService.sendMessage(dto);

        assertNotNull(result);
        assertEquals("всё видно", result.getContent());
        assertNotNull(result.getSentAt());

        verify(messagingTemplate).convertAndSend(eq("/topic/chat.4"), any(MessagesDto.class));
        verify(messagesRepository, times(1)).save(any(Messages.class));
    }

    @Test
    void sendMessage_senderNotFound_throwsException() {
        MessagesDto dto = new MessagesDto();
        dto.setSender("unknown");
        dto.setConversationId(4);

        when(usersRepository.findByUser("unknown")).thenReturn(null);

        assertThrows(RuntimeException.class, () -> messageService.sendMessage(dto));
        verifyNoInteractions(messagesRepository);
    }
}