package com.example.SupportSageTicketingSystem.controller;

import com.example.SupportSageTicketingSystem.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/login")
	public ResponseEntity<Void> login(@RequestBody Map<String, String> payload) {
		String email = payload.get("email");
		String password = payload.get("password");
		authService.initiateLogin(email, password);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PostMapping("/verify")
	public ResponseEntity<Map<String, Object>> verify(@RequestBody Map<String, String> payload) {
		String email = payload.get("email");
		String code = payload.get("code");
		Map<String, Object> result = authService.verifyCode(email, code);
		return new ResponseEntity<>(result, HttpStatus.OK);
	}

	@PostMapping("/forgot")
	public ResponseEntity<Void> forgot(@RequestBody Map<String, String> payload) {
		String email = payload.get("email");
		authService.forgotPassword(email);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PostMapping("/reset")
	public ResponseEntity<Void> reset(@RequestBody Map<String, String> payload) {
		String email = payload.get("email");
		String code = payload.get("code");
		String newPassword = payload.get("newPassword");
		authService.resetPassword(email, code, newPassword);
		return new ResponseEntity<>(HttpStatus.OK);
	}
}


