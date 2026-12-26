
let matchSocket;

function connectWebSocket() {

    const protocol =
        location.protocol === "https:" ? "wss://" : "ws://";

    const contextPath =
        location.pathname.substring(
            0,
            location.pathname.indexOf("/", 1)
        );

    const url =
        protocol + location.host +
        contextPath + "/ws?matchId=demo&since=0";

    matchSocket = new WebSocket(url);

    matchSocket.onopen = function() {
        console.log("Live connection established");
    };

    matchSocket.onmessage = function(event) {

        const data = JSON.parse(event.data);

        if (data.type === "ball") {
            loadScoreboard();
        }
    };

    matchSocket.onclose = function() {

        setTimeout(connectWebSocket, 3000);
    };

    matchSocket.onerror = function(error) {
        console.log("WebSocket error", error);
    };
}

connectWebSocket();
