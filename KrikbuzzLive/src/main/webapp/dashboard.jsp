
<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Krikbuzz Live - Dashboard</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

	<header class="navbar">

		<div class="logo">Krikbuzz Live</div>

		<nav>
			<a href="dashboard.jsp">Dashboard</a> <a href="#" id="logoutBtn">Logout</a>
		</nav>

	</header>

	<main class="dashboard">

		<h1>Welcome to Krikbuzz Live</h1>

		<p id="userName">Welcome, Cricket Fan!</p>

		<!-- LIVE SCORE -->

		<section class="dashboard-card">

			<h2>Live Match</h2>

			<h3 id="matchName">India vs Australia</h3>

			<div class="score-display">

				<h1 id="score">0 / 0</h1>

				<p>
					Overs: <span id="overs">0.0</span>
				</p>

				<p>
					Run Rate: <span id="runRate">0.00</span>
				</p>

			</div>

			<p id="connectionStatus">Connecting to live match...</p>

		</section>

		<!-- BALL BY BALL -->

		<section class="dashboard-card">

			<h2>Ball-by-Ball Commentary</h2>

			<div id="ballUpdates">Waiting for match updates...</div>

		</section>

		<!-- PREDICTIONS -->

		<section class="dashboard-card">

			<h2>Over Prediction</h2>

			<p>Predict the total runs in an upcoming over.</p>

			<form id="predictionForm">

				<label>Innings</label> <input type="number" id="innings" value="1"
					min="1" required> <label>Over Number</label> <input
					type="number" id="over" value="0" min="0" required> <label>Predicted
					Runs</label> <select id="bucket">

					<option value="0-5">0 - 5 Runs</option>

					<option value="6-10">6 - 10 Runs</option>

					<option value="11+">11+ Runs</option>

				</select>

				<button type="submit" class="btn">Submit Prediction</button>

			</form>

			<p id="predictionMessage"></p>

		</section>

		<!-- LEADERBOARD -->

		<section class="dashboard-card">

			<h2>Prediction Leaderboard</h2>

			<div id="leaderboard">Leaderboard will appear here.</div>

		</section>

		<!-- FAN CHAT -->

		<section class="dashboard-card">

			<h2>Fan Chat</h2>

			<div id="chatMessages"></div>

			<form id="chatForm">

				<input type="text" id="chatText" placeholder="Write a message..."
					maxlength="500" required>

				<button type="submit" class="btn">Send</button>

			</form>

			<p id="chatStatus"></p>

		</section>

		<!-- ASK MATCH -->

		<section class="dashboard-card">

			<h2>Ask the Match</h2>

			<p>Ask a question about the match data.</p>

			<form id="askForm">

				<input type="text" id="question"
					placeholder="Example: How many runs have been scored?" required>

				<button type="submit" class="btn">Ask</button>

			</form>

			<div id="answer"></div>

		</section>

	</main>

	<script>

const contextPath =
    "${pageContext.request.contextPath}";

const token = sessionStorage.getItem("token");

if (!token) {

    window.location.href =
        contextPath + "/login.jsp";

}

const user = JSON.parse(
    sessionStorage.getItem("user") || "{}"
);

document.getElementById("userName").textContent =
    "Welcome, " + (user.name || "Cricket Fan") + "!";

document.getElementById("logoutBtn")
.addEventListener("click", function() {

    sessionStorage.removeItem("token");

    sessionStorage.removeItem("user");

    window.location.href =
        contextPath + "/login.jsp";

});

</script>

	<script src="${pageContext.request.contextPath}/js/scoreboard.js"></script>
	<script src="${pageContext.request.contextPath}/js/websocket.js"></script>
	<script src="${pageContext.request.contextPath}/js/predictions.js"></script>
	<script src="${pageContext.request.contextPath}/js/chat.js"></script>

</body>
</html>
