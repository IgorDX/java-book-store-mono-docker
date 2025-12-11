package com.igor_dx.booknetwork.repository;

import com.igor_dx.booknetwork.user.Token;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token, Long> {
 Optional<Token> findByToken(String token);
}
