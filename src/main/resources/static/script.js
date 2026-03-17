let stompClient = null;

function connect(){

let socket = new SockJS('/chat');
stompClient = Stomp.over(socket);

stompClient.connect({}, function(frame){

console.log("Connected: " + frame);

stompClient.subscribe('/topic/messages', function(message){

showMessage(JSON.parse(message.body));

});

});

}

function sendMessage(){

let sender = document.getElementById("sender").value;
let receiver = document.getElementById("receiver").value;
let content = document.getElementById("message").value;

let chatMessage = {

sender: sender,
receiver: receiver,
content: content

};

stompClient.send("/app/sendMessage", {}, JSON.stringify(chatMessage));

}

function showMessage(message){

let chatBox = document.getElementById("chat-box");

let msg = document.createElement("div");

msg.className="message";

msg.innerHTML="<b>"+message.sender+": </b>"+message.content;

chatBox.appendChild(msg);

}

connect();