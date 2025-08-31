package com.example.SupportSageTicketingSystem.service;

import com.example.SupportSageTicketingSystem.exception.ResourceNotFoundException;
import com.example.SupportSageTicketingSystem.model.User;
import com.example.SupportSageTicketingSystem.model.VerificationToken;
import com.example.SupportSageTicketingSystem.repository.UserRepository;
import com.example.SupportSageTicketingSystem.repository.VerificationTokenRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

	private final UserRepository userRepository;
	private final VerificationTokenRepository tokenRepository;
	private final MailService mailService;
	private final SecretKey signingKey;

	public AuthService(UserRepository userRepository, VerificationTokenRepository tokenRepository, MailService mailService, com.example.SupportSageTicketingSystem.config.JwtConfig jwtConfig) {
		this.userRepository = userRepository;
		this.tokenRepository = tokenRepository;
		this.mailService = mailService;
		this.signingKey = jwtConfig.getSigningKey();
	}

	@Value("${app.jwt.ttlMinutes:60}")
	private long jwtTtlMinutes;

	public void initiateLogin(String email, String password) {
		User user = userRepository.findAll().stream()
			.filter(u -> email.equalsIgnoreCase(u.getEmail()) && password.equals(u.getPassword()) && Boolean.TRUE.equals(u.getIsActive()))
			.findFirst()
			.orElseThrow(() -> new ResourceNotFoundException("Invalid credentials"));
		String code = generateCode();
		VerificationToken token = new VerificationToken();
		token.setUser(user);
		token.setCode(code);
		token.setPurpose(VerificationToken.Purpose.LOGIN);
		token.setExpiresAt(LocalDateTime.now().plusMinutes(10));
		tokenRepository.save(token);
		mailService.sendEmail(user.getEmail(), "Your SupportSage verification code", "Your code is: " + code + " (expires in 10 minutes)");
	}

	public Map<String, Object> verifyCode(String email, String code) {
		User user = userRepository.findAll().stream()
			.filter(u -> email.equalsIgnoreCase(u.getEmail()))
			.findFirst()
			.orElseThrow(() -> new ResourceNotFoundException("User not found"));
		VerificationToken token = tokenRepository.findTopByUserAndPurposeAndConsumedFalseOrderByExpiresAtDesc(user, VerificationToken.Purpose.LOGIN)
			.orElseThrow(() -> new ResourceNotFoundException("No pending code"));
		if (token.getExpiresAt().isBefore(LocalDateTime.now()) || !token.getCode().equals(code)) {
			throw new ResourceNotFoundException("Invalid or expired code");
		}
		token.setConsumed(true);
		tokenRepository.save(token);
		String jwt = createJwt(user);
		Map<String, Object> result = new HashMap<>();
		result.put("token", jwt);
		Map<String, Object> userInfo = new HashMap<>();
		userInfo.put("userID", user.getUserID());
		userInfo.put("email", user.getEmail());
		userInfo.put("role", user.getRole() != null ? user.getRole().getRoleName() : null);
		result.put("user", userInfo);
		return result;
	}

	public void forgotPassword(String email) {
		User user = userRepository.findAll().stream()
			.filter(u -> email.equalsIgnoreCase(u.getEmail()))
			.findFirst()
			.orElseThrow(() -> new ResourceNotFoundException("User not found"));
		String code = generateCode();
		VerificationToken token = new VerificationToken();
		token.setUser(user);
		token.setCode(code);
		token.setPurpose(VerificationToken.Purpose.RESET);
		token.setExpiresAt(LocalDateTime.now().plusMinutes(15));
		tokenRepository.save(token);
		mailService.sendEmail(user.getEmail(), "SupportSage password reset code", "Your reset code is: " + code);
	}

	public void resetPassword(String email, String code, String newPassword) {
		User user = userRepository.findAll().stream()
			.filter(u -> email.equalsIgnoreCase(u.getEmail()))
			.findFirst()
			.orElseThrow(() -> new ResourceNotFoundException("User not found"));
		VerificationToken token = tokenRepository.findTopByUserAndPurposeAndConsumedFalseOrderByExpiresAtDesc(user, VerificationToken.Purpose.RESET)
			.orElseThrow(() -> new ResourceNotFoundException("No pending reset code"));
		if (token.getExpiresAt().isBefore(LocalDateTime.now()) || !token.getCode().equals(code)) {
			throw new ResourceNotFoundException("Invalid or expired code");
		}
		token.setConsumed(true);
		tokenRepository.save(token);
		user.setPassword(newPassword);
		userRepository.save(user);
	}

	private String generateCode() {
		SecureRandom random = new SecureRandom();
		int num = random.nextInt(900000) + 100000; // 6-digit
		return Integer.toString(num);
	}

	private String createJwt(User user) {
		Date now = new Date();
		Date exp = new Date(now.getTime() + jwtTtlMinutes * 60_000);
		return Jwts.builder()
			.setSubject(String.valueOf(user.getUserID()))
			.claim("role", user.getRole() != null ? user.getRole().getRoleName() : null)
			.setIssuedAt(now)
			.setExpiration(exp)
			.signWith(signingKey, SignatureAlgorithm.HS256)
			.compact();
	}
}


