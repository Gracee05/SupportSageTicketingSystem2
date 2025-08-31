package com.example.SupportSageTicketingSystem.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

	private final SecretKey signingKey;

	public JwtAuthFilter(JwtConfig jwtConfig) {
		this.signingKey = jwtConfig.getSigningKey();
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
		// Skip JWT processing for permitted endpoints
		String requestURI = request.getRequestURI();
		if (requestURI.startsWith("/api/auth/") || 
			requestURI.startsWith("/api/tickets/") || 
			requestURI.startsWith("/api/attachments/") ||
			requestURI.startsWith("/v3/api-docs/") || 
			requestURI.startsWith("/swagger-ui/") || 
			requestURI.equals("/swagger-ui.html")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		String authHeader = request.getHeader("Authorization");
		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			String token = authHeader.substring(7);
			try {
				Claims claims = Jwts.parser()
					.setSigningKey(signingKey)
					.parseClaimsJws(token)
					.getBody();
				String userId = claims.getSubject();
				String role = claims.get("role", String.class);
				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
					userId,
					null,
					role != null ? List.of(new SimpleGrantedAuthority("ROLE_" + role)) : List.of()
				);
				SecurityContextHolder.getContext().setAuthentication(authentication);
			} catch (Exception ignored) {}
		}
		filterChain.doFilter(request, response);
	}
}


