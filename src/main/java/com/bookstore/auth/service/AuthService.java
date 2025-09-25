package com.bookstore.auth.service;

import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bookstore.auth.entity.User;
import com.bookstore.auth.exception.InvalidCredentialsException;
import com.bookstore.auth.exception.UsernameAlreadyExistsException;
import com.bookstore.auth.repository.UserRepository;
import com.bookstore.auth.security.JwtUtil;

@Service
public class AuthService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	/**
	 * @param userRepository
	 * @param passwordEncoder
	 * @param jwtUtil
	 */
	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}
	
	//Register user
	public String register(String username, String password, String role) {
		if(userRepository.existsByUsername(username)) {
			throw new UsernameAlreadyExistsException("Username already taken: "+username);
		}
		String encodedPassword = passwordEncoder.encode(password);
		
		User user = new User(username, encodedPassword, role.toUpperCase());
		userRepository.save(user);
		return "User registered successfully";
	}
	
	//Login user
	public String login(String username, String password) {
		Optional<User> optionalUser = userRepository.findByUsername(username);
		
		if(optionalUser.isEmpty()) {
			throw new RuntimeException("Invalid username or password");
		}
		
		User user = optionalUser.get();
		if(!passwordEncoder.matches(password, user.getPassword())) {
				throw new InvalidCredentialsException("Invalid username or password");
		}
		return jwtUtil.generateToken(user.getUsername(), user.getRole());
	}
}
