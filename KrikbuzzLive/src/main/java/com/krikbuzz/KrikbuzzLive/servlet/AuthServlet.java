
package com.krikbuzz.KrikbuzzLive.servlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.krikbuzz.KrikbuzzLive.dao.UserDAO;
import com.krikbuzz.KrikbuzzLive.model.User;
import com.krikbuzz.KrikbuzzLive.util.JwtUtil;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/api/auth/*")
public class AuthServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final Gson gson = new Gson();
    private final UserDAO dao = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        Map<String, Object> result = new HashMap<>();

        try {

            Map<?, ?> data = gson.fromJson(
                    request.getReader(), Map.class);

            if (data == null) {
                response.setStatus(400);
                result.put("error", "Empty request");
                response.getWriter().write(gson.toJson(result));
                return;
            }

            String path = request.getPathInfo();

            if (path == null) {
                response.sendError(404);
                return;
            }

            String email = value(data, "email");
            String password = value(data, "password");

            User user;

            if ("/signup".equals(path)) {

                String name = value(data, "name");

                if (name.isBlank() || email.isBlank()
                        || password.length() < 8) {

                    response.setStatus(400);
                    result.put("error",
                            "Enter valid details. Password must have at least 8 characters.");

                    response.getWriter().write(gson.toJson(result));
                    return;
                }

                if (!email.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

                    response.setStatus(400);
                    result.put("error", "Invalid email");

                    response.getWriter().write(gson.toJson(result));
                    return;
                }

                if (!dao.register(name, email, password)) {

                    response.setStatus(409);
                    result.put("error", "Registration failed");

                    response.getWriter().write(gson.toJson(result));
                    return;
                }

                user = dao.login(email, password);

            } else if ("/login".equals(path)) {

                user = dao.login(email, password);

                if (user == null) {

                    response.setStatus(401);
                    result.put("error", "Invalid email or password");

                    response.getWriter().write(gson.toJson(result));
                    return;
                }

            } else {

                response.sendError(404);
                return;
            }

            if (user == null) {

                response.setStatus(500);
                result.put("error",
                        "Unable to complete authentication");

                response.getWriter().write(gson.toJson(result));
                return;
            }

            String token = JwtUtil.generateToken(
                    user.getId(),
                    user.getEmail(),
                    user.getRole()
            );

            result.put("token", token);
            result.put("user", user);

            response.setStatus(200);
            response.getWriter().write(gson.toJson(result));

        } catch (Exception e) {

            e.printStackTrace();

            response.setStatus(500);
            result.put("error", "Internal server error");

            response.getWriter().write(gson.toJson(result));
        }
    }

    private String value(Map<?, ?> data, String key) {

        Object value = data.get(key);

        return value == null ? "" : value.toString().trim();
    }
}
