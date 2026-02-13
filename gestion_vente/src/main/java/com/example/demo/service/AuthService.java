package com.example.demo.service;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Users;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;

@Service
public class AuthService {
	
	@Autowired
	private UserRepository userRepository;
	
	public String login(String login, String pass) {
		Users user = userRepository.findByLogin(login);
		
		if(user == null || !user.getPass().equals(pass)) {
			throw new RuntimeException("Login et mot de passe incorrect");
			
		}
		
		return JwtUtil.generateToken(login);
	}
	

}
