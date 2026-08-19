package com.somename.messenger1.authentification;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.somename.messenger1.users.UserRepo;
import com.somename.messenger1.users.Users;
import jakarta.servlet.http.HttpSession;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegisterServiceTest {

    @Mock private UserRepo userRepo;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private HttpSession session;

    @InjectMocks private RegisterService registerService;

    @Test
    void registerFunc_success_newUser() {
        when(userRepo.findByUser("newuser")).thenReturn(null);
        when(passwordEncoder.encode("123")).thenReturn("encoded_pass");
        when(userRepo.save(any(Users.class))).thenReturn(new Users());

        ResponseEntity<?> response = registerService.registerFunc("newuser", "123", session);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(passwordEncoder).encode("123");
        verify(userRepo).save(any(Users.class));
        verify(session).setAttribute("userLogin", "newuser");
    }

    @Test
    void registerFunc_userAlreadyExists() {
        when(userRepo.findByUser("exists")).thenReturn(new Users());

        ResponseEntity<?> response = registerService.registerFunc("exists", "123", session);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        verify(userRepo, never()).save(any());
        verify(passwordEncoder, never()).encode(any());
    }
}