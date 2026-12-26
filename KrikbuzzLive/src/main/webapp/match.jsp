
<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>

<title>Krikbuzz Live Match</title>

<link rel="stylesheet" href="css/style.css">

</head>

<body>

	<h1>Krikbuzz Live</h1>

	<section class="score-card">

		<h2>India vs Australia</h2>

		<h1 id="score">0 / 0</h1>

		<p>
			Overs: <span id="overs">0.0</span>
		</p>

		<p>
			Run Rate: <span id="runRate">0.00</span>
		</p>

		<h3>Ball Updates</h3>

		<div id="ballUpdates"></div>

	</section>

	<section>

		<h2>Make Your Prediction</h2>

		<select id="predictionBucket">

			<option value="0-5">0-5 Runs</option>

			<option value="6-10">6-10 Runs</option>

			<option value="11+">11+ Runs</option>

		</select>

		<button onclick="submitPrediction()">Submit Prediction</button>

		<p id="predictionResult"></p>

		<h3>Leaderboard</h3>

		<div id="leaderboard"></div>

	</section>

	<section>

		<h2>Fan Chat</h2>

		<div id="chatMessages"></div>

		<input type="text" id="chatInput" placeholder="Write your message">

		<button onclick="sendChatMessage()">Send</button>

		<p id="chatStatus"></p>

	</section>

	<script src="js/scoreboard.js"></script>
	<script src="js/websocket.js"></script>
	<script src="js/predictions.js"></script>
	<script src="js/chat.js"></script>

</body>
</html>
