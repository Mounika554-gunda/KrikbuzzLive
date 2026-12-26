function getPredictionContextPath() {

    var path = window.location.pathname;
    var slashIndex = path.indexOf("/", 1);

    if (slashIndex === -1) {
        return "";
    }

    return path.substring(0, slashIndex);
}

function submitPrediction(event) {

    if (event) {
        event.preventDefault();
    }

    var innings = document.getElementById("innings").value;
    var over = document.getElementById("over").value;
    var bucket = document.getElementById("bucket").value;

    var token = sessionStorage.getItem("token");

    var messageElement =
        document.getElementById("predictionMessage");

    if (!token) {
        messageElement.textContent = "Please login again.";
        return;
    }

    var prediction = {
        innings: Number(innings),
        over: Number(over),
        bucket: bucket
    };

    var xhr = new XMLHttpRequest();

    var url = getPredictionContextPath() +
        "/api/matches/demo/predictions";

    xhr.open("POST", url, true);

    xhr.setRequestHeader("Content-Type", "application/json");

    xhr.setRequestHeader("Authorization", "Bearer " + token);

    xhr.onreadystatechange = function () {

        if (xhr.readyState === 4) {

            var result;

            try {
                result = JSON.parse(xhr.responseText);
            } catch (error) {
                messageElement.textContent =
                    "Invalid response from server.";
                return;
            }

            if (xhr.status >= 200 && xhr.status < 300) {

                messageElement.textContent =
                    result.message || "Prediction submitted successfully!";

                loadLeaderboard();

            } else {

                messageElement.textContent =
                    result.message || result.error ||
                    "Unable to submit prediction.";
            }
        }
    };

    xhr.send(JSON.stringify(prediction));
}

function loadLeaderboard() {

    var xhr = new XMLHttpRequest();

    var url = getPredictionContextPath() +
        "/api/matches/demo/leaderboard";

    xhr.open("GET", url, true);

    xhr.onreadystatechange = function () {

        if (xhr.readyState === 4 && xhr.status === 200) {

            try {

                var data = JSON.parse(xhr.responseText);

                var players = data.leaderboard || data;

                var area = document.getElementById("leaderboard");

                if (!area) {
                    return;
                }

                area.innerHTML = "";

                for (var i = 0; i < players.length; i++) {

                    var player = players[i];

                    var item = document.createElement("p");

                    item.textContent =
                        (i + 1) + ". " +
                        (player.name || player.email || "Player") +
                        " - " + (player.points || 0) + " points";

                    area.appendChild(item);
                }

            } catch (error) {

                console.log("Leaderboard error: " + error);

            }
        }
    };

    xhr.send();
}

var predictionForm = document.getElementById("predictionForm");

if (predictionForm) {

    predictionForm.addEventListener(
        "submit",
        submitPrediction
    );
}

loadLeaderboard();