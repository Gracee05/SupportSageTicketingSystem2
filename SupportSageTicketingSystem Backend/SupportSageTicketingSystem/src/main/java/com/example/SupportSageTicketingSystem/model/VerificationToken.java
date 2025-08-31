package com.example.SupportSageTicketingSystem.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "verification_tokens")
public class VerificationToken {

	public enum Purpose { LOGIN, RESET }

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@Column(nullable = false, length = 10)
	private String code;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 10)
	private Purpose purpose;

	@Column(nullable = false)
	private LocalDateTime expiresAt;

	@Column(nullable = false)
	private Boolean consumed = false;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public User getUser() { return user; }
	public void setUser(User user) { this.user = user; }

	public String getCode() { return code; }
	public void setCode(String code) { this.code = code; }

	public Purpose getPurpose() { return purpose; }
	public void setPurpose(Purpose purpose) { this.purpose = purpose; }

	public LocalDateTime getExpiresAt() { return expiresAt; }
	public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }

	public Boolean getConsumed() { return consumed; }
	public void setConsumed(Boolean consumed) { this.consumed = consumed; }
}


