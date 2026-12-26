
<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Krikbuzz Live - Login</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

	<div class="auth-container">

		<div class="auth-card">

			<h1>Krikbuzz Live</h1>

			<h2>Welcome Back!</h2>

			<p>Login to continue your cricket experience.</p>

			<form id="loginForm">

				<label>Email Address</label> <input type="email" id="email"
					placeholder="Enter your email" required> <label>Password</label>

				<input type="password" id="password"
					placeholder="Enter your password" required>

				<button type="submit" class="btn full-btn">Login</button>

			</form>

			<p id="message"></p>

			<p class="auth-link">
				Don't have an account? <a href="signup.jsp">Create Account</a>
			</p>

			<a href="index.jsp">Back to Home</a>

		</div>

	</div>

	<script>

const contextPath =
    "${pageContext.request.contextPath}";

document.getElementById("loginForm")
.addEventListener("submit", async function(event) {

    event.preventDefault();

    const email =
        document.getElementById("email").value;

    const password =
        document.getElementById("password").value;

    const message =
        document.getElementById("message");

    try {

        const response = await fetch(
            contextPath + "/api/auth/login",
            {
                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify({
                    email: email,
                    password: password
                })
            }
        );

        const data = await response.json();

        if (response.ok && data.token) {

            sessionStorage.setItem(
                "token", data.token
            );

            sessionStorage.setItem(
                "user", JSON.stringify(data.user)
            );

            window.location.href =
                contextPath + "/dashboard.jsp";

        } else {

            message.textContent =
                data.error || "Login failed. Check your details.";

        }

    } catch (error) {

        message.textContent =
            "Unable to connect to the server.";

        console.error(error);

    }

});

</script>

</body>
</html>
