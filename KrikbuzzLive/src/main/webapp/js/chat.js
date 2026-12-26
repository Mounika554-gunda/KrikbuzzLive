function getChatContextPath() {

    var path = window.location.pathname;
    var slashIndex = path.indexOf("/", 1);

    if (slashIndex === -1) {
        return "";
    }

    return path.substring(0, slashIndex);
}

function sendChatMessage(event) {

    if (event) {
        event.preventDefault();
    }

    var input = document.getElementById("chatText");
    var status = document.getElementById("chatStatus");

    var message = input.value.trim();

    var token = sessionStorage.getItem("token");

    if (message === "") {
        status.textContent = "Please enter a message.";
        return;
    }

    if (!token) {
        status.textContent = "Please login again.";
        return;
    }

    var xhr = new XMLHttpRequest();

    var url = getChatContextPath() +
        "/api/matches/demo/chat";

    xhr.open("POST", url, true);

    xhr.setRequestHeader("Content-Type", "application/json");

    xhr.setRequestHeader("Authorization", "Bearer " + token);

    xhr.onreadystatechange = function () {

        if (xhr.readyState === 4) {

            var result;

            try {
                result = JSON.parse(xhr.responseText);
            } catch (error) {
                status.textContent = "Invalid server response.";
                return;
            }

            if (xhr.status >= 200 && xhr.status < 300) {

                status.textContent = "Message sent successfully!";

                addChatMessage(message);

                input.value = "";

            } else {

                status.textContent =
                    result.message || result.error ||
                    "Unable to send message.";
            }
        }
    };

    var requestData = {
        text: message
    };

    xhr.send(JSON.stringify(requestData));
}

function addChatMessage(message) {

    var area = document.getElementById("chatMessages");

    if (!area) {
        return;
    }

    var item = document.createElement("p");

    item.textContent = message;

    area.appendChild(item);
}

var chatForm = document.getElementById("chatForm");

if (chatForm) {

    chatForm.addEventListener(
        "submit",
        sendChatMessage
    );
}