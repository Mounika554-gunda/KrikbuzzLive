
let socket;

function connectLiveMatch() {

    const protocol =
        window.location.protocol === "https:"
            ? "wss://"
            : "ws://";

    const contextPath =
        window.location.pathname.split("/")[1];

    const wsUrl =
        protocol + window.location.host +
        "/" + contextPath + "/ws";

    socket = new WebSocket(wsUrl);

    socket.onopen = function() {
        console.log("Connected to live match");
    };

    socket.onmessage = function(event) {

        const data = JSON.parse(event.data);

        if (data.type === "ball") {

            console.log("New ball:", data);

            loadScoreboard();
        }
    };

    socket.onclose = function() {

        console.log("Connection closed. Reconnecting...");

        setTimeout(connectLiveMatch, 3000);
    };

    socket.onerror = function(error) {

        console.log("WebSocket error:", error);
    };
}

connectLiveMatch();
