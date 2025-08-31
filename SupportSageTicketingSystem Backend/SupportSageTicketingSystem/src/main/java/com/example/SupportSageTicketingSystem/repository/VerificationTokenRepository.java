package com.example.SupportSageTicketingSystem.repository;

import com.example.SupportSageTicketingSystem.model.User;
import com.example.SupportSageTicketingSystem.model.VerificationToken;
import com.example.SupportSageTicketingSystem.model.VerificationToken.Purpose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {
	Optional<VerificationToken> findTopByUserAndPurposeAndConsumedFalseOrderByExpiresAtDesc(User user, Purpose purpose);
}


