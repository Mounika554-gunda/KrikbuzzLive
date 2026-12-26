
<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Krikbuzz Live - Signup</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

	<div class="auth-container">

		<div class="auth-card">

			<h1>Krikbuzz Live</h1>

			<h2>Create Your Account</h2>

			<p>Join our cricket community.</p>

			<form id="signupForm">

				<label>Full Name</label> <input type="text" id="name"
					placeholder="Enter your name" required> <label>Email
					Address</label> <input type="email" id="email"
					placeholder="Enter your email" required> <label>Password</label>

				<input type="password" id="password" placeholder="Create a password"
					minlength="8" required>

				<button type="submit" class="btn full-btn">Register</button>

			</form>

			<p id="message"></p>

			<p class="auth-link">
				Already have an account? <a href="login.jsp">Login Here</a>
			</p>

			<a href="index.jsp">Back to Home</a>

		</div>

	</div>

	<script>

const contextPath =
    "${pageContext.request.contextPath}";

document.getElementById("signupForm")
.addEventListener("submit", async function(event) {

    event.preventDefault();

    const name =
        document.getElementById("name").value;

    const email =
        document.getElementById("email").value;

    const password =
        document.getElementById("password").value;

    const message =
        document.getElementById("message");

    try {

        const response = await fetch(
            contextPath + "/api/auth/signup",
            {
                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify({
                    name: name,
                    email: email,
                    password: password
                })
            }
        );

        const data = await response.json();

        if (response.ok) {

            message.textContent =
                "Registration successful! Please login.";

            message.style.color = "green";

            document.getElementById("signupForm").reset();

        } else {

            message.textContent =
                data.error || "Registration failed.";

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
