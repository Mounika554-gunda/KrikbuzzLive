
package com.krikbuzz.KrikbuzzLive.util;

import jakarta.servlet.http.HttpServletRequest;

public class RoleUtil {

	public static boolean isAdmin(HttpServletRequest request) {

		Object role = request.getAttribute("role");

		return "admin".equals(role);
	}
}
