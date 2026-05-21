package com.Karthikeya.ecommerce.Ai_service_8_util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

public class SecurityUtil {

	private SecurityUtil() {
	}

	public static String getTokenFromSecurityContext() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		if (authentication == null) {
			throw new RuntimeException("No authentication found");
		}

		if (authentication instanceof JwtAuthenticationToken jwtAuth) {
			return jwtAuth.getToken().getTokenValue();
		}

		throw new RuntimeException("Invalid authentication type");
	}

	public static String getUserId() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		JwtAuthenticationToken jwtToken = (JwtAuthenticationToken) authentication;

		return jwtToken.getToken().getSubject();
	}
}