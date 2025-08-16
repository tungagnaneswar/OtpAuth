package com.kodnest.app.services;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.kodnest.app.entities.Token;
import com.kodnest.app.entities.User;
import com.kodnest.app.repositories.TokenRepository;
import com.kodnest.app.repositories.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private TokenRepository tokenRepository;

	@Autowired
	private JavaMailSender mailSender;

	public UserService(UserRepository userRepository, TokenRepository tokenRepository, JavaMailSender mailSender) {
		this.userRepository = userRepository;
		this.tokenRepository = tokenRepository;
		this.mailSender = mailSender;
	}

	public User findUserByUsername(String username) {
		return userRepository.findByUsername(username);
	}

	public void sendOtp(User user) {
		String otp = String.format("%06d", new Random().nextInt(999999));

		Token token = new Token();
		token.setUser(user);
		token.setOtp(otp);
		token.setCreatedAt(LocalDateTime.now());
		tokenRepository.save(token);

		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(user.getEmail());
		message.setSubject("Your OTP Code");
		message.setText("Your OTP code is: " + otp);
		mailSender.send(message);
	}

	public boolean verifyOtp(String otp) {
		Token token = tokenRepository.findByOtp(otp);
		if (token == null)
			return false;

		if (ChronoUnit.MINUTES.between(token.getCreatedAt(), LocalDateTime.now()) > 1) {
			tokenRepository.delete(token);
			return false;
		}
		
		return true;
	}
}
