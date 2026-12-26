
package com.krikbuzz.KrikbuzzLive.util;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtUtil {

	private static final String SECRET = System.getenv("KRIKBUZZ_JWT_SECRET");

	private static final long EXPIRATION = 1000L * 60 * 60 * 8;

	private static SecretKey getKey() {

		if (SECRET == null || SECRET.length() < 32) {
			throw new IllegalStateException("Set KRIKBUZZ_JWT_SECRET to a strong secret");
		}

		return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
	}

	public static String generateToken(int id, String email, String role) {

		long now = System.currentTimeMillis();

		return Jwts.builder().subject(String.valueOf(id)).claim("email", email).claim("role", role)
				.issuedAt(new Date(now)).expiration(new Date(now + EXPIRATION)).signWith(getKey()).compact();
	}

	public static Claims validateToken(String token) {

		return Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token).getPayload();
	}
}
