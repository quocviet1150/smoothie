package com.vietnq.smoothie.repository;

import com.vietnq.smoothie.entity.VerificationToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {
    Optional<VerificationToken> findByToken(String token);
    Optional<VerificationToken> findByUser_UserId(Long userId);
    void deleteByUser_UserId(Long userId);
}