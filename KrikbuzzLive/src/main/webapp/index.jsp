
<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Krikbuzz Live - Home</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

	<header class="navbar">

		<div class="logo">Krikbuzz Live</div>

		<nav>
			<a href="index.jsp">Home</a> <a href="login.jsp">Login</a> <a
				href="signup.jsp">Register</a>
		</nav>

	</header>

	<section class="hero">

		<div class="hero-content">

			<h1>Welcome to Krikbuzz Live</h1>

			<h2>Your Cricket. Your Match. Your Moment.</h2>

			<p>Experience live cricket scores, ball-by-ball updates,
				predictions, leaderboards and fan discussions in one place.</p>

			<div class="hero-buttons">

				<a href="login.jsp" class="btn"> Login </a> <a href="signup.jsp"
					class="btn secondary-btn"> Create Account </a>

			</div>

		</div>

	</section>

	<section class="features">

		<h2>Explore Krikbuzz Live</h2>

		<div class="feature-container">

			<div class="feature-card">
				<h3>Live Scores</h3>
				<p>Follow live scores and ball-by-ball updates.</p>
			</div>

			<div class="feature-card">
				<h3>Predictions</h3>
				<p>Predict runs for upcoming overs.</p>
			</div>

			<div class="feature-card">
				<h3>Leaderboard</h3>
				<p>View prediction points and rankings.</p>
			</div>

			<div class="feature-card">
				<h3>Fan Chat</h3>
				<p>Discuss cricket with other fans.</p>
			</div>

		</div>

	</section>

	<footer>
		<p>© 2026 Krikbuzz Live. All Rights Reserved.</p>
	</footer>

</body>
</html>
