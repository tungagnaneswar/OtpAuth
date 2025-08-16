package com.kodnest.app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kodnest.app.entities.Token;

@Repository
public interface TokenRepository extends JpaRepository<Token, Integer> {
    Token findByOtp(String otp);
}
