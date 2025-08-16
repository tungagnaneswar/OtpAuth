package com.kodnest.app.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table
@Setter
@Getter
public class Token {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
	private String otp;
	private LocalDateTime createdAt;

	public Token() {
		super();
	}

	public Token(int id, User user, String otp, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.user = user;
		this.otp = otp;
		this.createdAt = createdAt;
	}

	public Token(User user, String otp, LocalDateTime createdAt) {
		super();
		this.user = user;
		this.otp = otp;
		this.createdAt = createdAt;
	}

	public Token(User user, String otp) {
		super();
		this.user = user;
		this.otp = otp;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	

}
