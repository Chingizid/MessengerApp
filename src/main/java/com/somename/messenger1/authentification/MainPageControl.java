package com.somename.messenger1.authentification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


import jakarta.servlet.http.HttpSession;

@Controller
public class MainPageControl {
	
    private final RegisterService doRegistration;
    private final AuthService doAuth;
      
    @Autowired
    public MainPageControl(RegisterService registerService, AuthService authService) {
        this.doRegistration = registerService;
        this.doAuth = authService;
    }
    
	@GetMapping("/mainpage")
	public String showPage() {
		return"forward:/vue-main/index.html";
	}
	
	@PostMapping("/auth")
	@ResponseBody
	public ResponseEntity<?> handleAuth(
			@RequestParam("login") String user,
			@RequestParam("password") String password,
			HttpSession session) {
		
		return doAuth.authFunc(user,password, session);
	}
	
	
	@PostMapping("/register")
	@ResponseBody
	public ResponseEntity<?> handleRegister(
			@RequestParam("login") String user,
			@RequestParam("password") String password,
			HttpSession session) {
		
		return doRegistration.registerFunc(user, password, session);
    }
    
}
