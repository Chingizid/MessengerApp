package com.somename.messenger1.search;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.somename.messenger1.users.UserRepo;
import com.somename.messenger1.users.Users;

import jakarta.servlet.http.HttpSession;

@Service
public class SearchService {
	
	@Autowired
	private UserRepo userRepo;
	
	public ResponseEntity<?> handleSearch(String searchfield, HttpSession session){
		searchfield = searchfield.replaceAll(" ","");
		Users user = userRepo.findByUser(searchfield);
		
		if(user == null) {
			return ResponseEntity.ok(Collections.emptyList());
		}
		
		List<Map<String, Object>> result = List.of(Map.of(
		        "id", user.getId(),
		        "username", user.getUser()
		    ));
		
		return ResponseEntity.ok(result);
		
	}
}
