package com.somename.messenger1.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		return http
		        .csrf(csrf -> csrf.disable())
		        .formLogin(form -> form.disable())
		        .httpBasic(basic -> basic.disable())
		        
		        .authorizeHttpRequests(auth -> auth
		        		.requestMatchers("/vue-main/**").permitAll()
		                .requestMatchers("/vue-main", "/vue-main/").permitAll()
		                .requestMatchers("/", "/index.html", "/mainpage").permitAll()
		                .requestMatchers("/auth", "/register", "/userlist").permitAll()
		                .requestMatchers("/*.css", "/*.js", "/favicon.ico", "/js-user.js").permitAll()
		                .requestMatchers("/ws-chat/**").permitAll()
		                .requestMatchers("/topic/**").permitAll()
		            .anyRequest().authenticated()
		        )
		        .build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }
	
}
