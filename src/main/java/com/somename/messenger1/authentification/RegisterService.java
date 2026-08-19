package com.somename.messenger1.authentification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.somename.messenger1.users.UserRepo;
import com.somename.messenger1.users.Users;

import jakarta.servlet.http.HttpSession;


@Service
public class RegisterService {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public ResponseEntity<?> registerFunc(String login, String password, HttpSession session){
		Users user = userRepo.findByUser(login);
		if(user == null ) {
			createUser(login,password);
			session.setAttribute("userLogin", login);
			return ResponseEntity.ok().build();
		}
		else {
			return ResponseEntity
		        .status(HttpStatus.CONFLICT)
		        .body("Пользователь уже существует");
		}
	}
	public void createUser(String login, String password) {
    	Users user = new Users();
    	user.setPassword(passwordEncoder.encode(password));
    	user.setUser(login);
    	userRepo.save(user);
    }

}
