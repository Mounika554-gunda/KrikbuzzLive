
package com.krikbuzz.KrikbuzzLive.filter;

import java.io.IOException;

import com.krikbuzz.KrikbuzzLive.util.JwtUtil;

import io.jsonwebtoken.Claims;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter("/api/*")
public class AuthFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;

		HttpServletResponse res = (HttpServletResponse) response;

		String path = req.getRequestURI().substring(req.getContextPath().length());

		if (path.equals("/api/health") || path.equals("/api/auth/signup") || path.equals("/api/auth/login")) {

			chain.doFilter(request, response);
			return;
		}

		String header = req.getHeader("Authorization");

		if (header == null || !header.startsWith("Bearer ")) {
			res.sendError(401, "Authentication required");
			return;
		}

		try {

			String token = header.substring(7);

			Claims claims = JwtUtil.validateToken(token);

			req.setAttribute("userId", Integer.parseInt(claims.getSubject()));

			req.setAttribute("userEmail", claims.get("email", String.class));

			req.setAttribute("role", claims.get("role", String.class));

			chain.doFilter(request, response);

		} catch (Exception e) {

			res.sendError(401, "Invalid or expired token");
		}
	}
}
