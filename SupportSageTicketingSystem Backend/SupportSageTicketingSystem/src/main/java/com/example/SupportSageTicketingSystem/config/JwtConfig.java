package com.example.SupportSageTicketingSystem.config;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Component
public class JwtConfig {

	@Value("${app.jwt.secret:change-me}")
	private String jwtSecret;

	public SecretKey getSigningKey() {
		byte[] secretBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
		if (secretBytes.length < 32) {
			// Derive a 256-bit key from the provided secret via SHA-256
			try {
				MessageDigest digest = MessageDigest.getInstance("SHA-256");
				secretBytes = digest.digest(secretBytes);
			} catch (NoSuchAlgorithmException e) {
				// Fallback to a generated key if SHA-256 is unavailable (highly unlikely)
				return Keys.secretKeyFor(SignatureAlgorithm.HS256);
			}
		}
		return Keys.hmacShaKeyFor(secretBytes);
	}
}


