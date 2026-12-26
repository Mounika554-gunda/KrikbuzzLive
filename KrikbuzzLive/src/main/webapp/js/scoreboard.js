var matchId = "demo";

function getContextPath() {
    var path = window.location.pathname;
    var slashIndex = path.indexOf("/", 1);

    if (slashIndex === -1) {
        return "";
    }

    return path.substring(0, slashIndex);
}

function loadScoreboard() {

    var contextPath = getContextPath();
    var url = contextPath + "/api/matches/" + matchId + "/balls?since=0";

    var xhr = new XMLHttpRequest();

    xhr.open("GET", url, true);

    xhr.onreadystatechange = function () {

        if (xhr.readyState === 4) {

            if (xhr.status === 200) {

                try {

                    var data = JSON.parse(xhr.responseText);
                    var balls = data.balls || [];

                    var runs = 0;
                    var wickets = 0;
                    var legalBalls = 0;

                    var ballArea = document.getElementById("ballUpdates");

                    if (ballArea) {
                        ballArea.innerHTML = "";
                    }

                    for (var i = 0; i < balls.length; i++) {

                        var ball = balls[i];

                        runs += Number(ball.runs || 0);
                        runs += Number(ball.extras || 0);

                        wickets += Number(ball.wickets || 0);

                        if (ball.legalBall === true ||
                            ball.legal_ball === true) {
                            legalBalls++;
                        }

                        if (ballArea) {

                            var item = document.createElement("p");

                            item.textContent =
                                "Over " + ball.overNumber +
                                " - Runs: " + ball.runs +
                                ", Wickets: " + ball.wickets;

                            ballArea.appendChild(item);
                        }
                    }

                    var overs = Math.floor(legalBalls / 6) +
                        "." + (legalBalls % 6);

                    var runRate = 0;

                    if (legalBalls > 0) {
                        runRate = (runs / (legalBalls / 6)).toFixed(2);
                    }

                    var scoreElement =
                        document.getElementById("score");

                    var oversElement =
                        document.getElementById("overs");

                    var runRateElement =
                        document.getElementById("runRate");

                    if (scoreElement) {
                        scoreElement.textContent =
                            runs + "/" + wickets;
                    }

                    if (oversElement) {
                        oversElement.textContent = overs;
                    }

                    if (runRateElement) {
                        runRateElement.textContent = runRate;
                    }

                } catch (error) {

                    console.log("Scoreboard data error: " + error);

                }

            } else {

                console.log("Unable to load scoreboard. Status: " +
                    xhr.status);

            }
        }
    };

    xhr.send();
}

loadScoreboard();