package com.somename.messenger1.authentification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;


@Service
public class AuthService {
	
	@Autowired
	private AuthenticationManager autentificationManager; 
	
	public ResponseEntity<?> authFunc(String login, String password, HttpSession session){
		try {
			Authentication authentication =  autentificationManager.authenticate(new UsernamePasswordAuthenticationToken(login, password));
			SecurityContextHolder.getContext().setAuthentication(authentication);
			session.setAttribute("SPRING_SECURITY_CONTEXT", 
		                SecurityContextHolder.getContext());
			 return ResponseEntity.ok()
		                .body("{\"status\": \"success\", \"message\": \"Login successful\"}");
		} catch(BadCredentialsException e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                .body("{\"status\": \"error\", \"message\": \"Invalid username or password\"}");
			
		}
	}
}
