package com.somename.messenger1.search;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;

@RestController
public class SearchController {
	private SearchService searchService;
	
	public SearchController(SearchService searchService) {
		this.searchService = searchService;
	}
	
	@PostMapping("/founduser")
	public ResponseEntity<?> handleSearch(
			@RequestParam("searchfield") String searchfield,
			HttpSession session) {
		return searchService.handleSearch(searchfield,session);
		
	}
}
