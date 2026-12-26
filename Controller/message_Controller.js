/*document.querySelector(".open-btn").addEventListener('click',openbtn);


document.getElementById("message-close-btn").addEventListener('click',close_btn_chatbox);

const message_area=document.querySelector(".input-group");
const message = document.querySelector(".form-control");
const usermessage=localStorage.getItem("userMessage");
const chatBody=document.getElementById("chat_history");

if(usermessage){
    const msgDiv= document.createElement("div");
    msgDiv.className="p-3 rounded-4 bg-primary text-white align-self-end mb-2";
msgDiv.textContent=usermessage;
//chatBody.appendChild(msgDiv);

 }

 function close_btn_chatbox(event) {
    console.log(event.type);
    console.log(event.target);
    document.querySelector(".message-box").style.display = "none";
    document.querySelector(".open-btn").style.display = "block";

}
function openbtn(event){
    console.log(event.target);
    console.log(event.type);
    document.querySelector(".message-box").style.display='block';
    document.querySelector(".open-btn").style.display = "none";

}

message_area.addEventListener("keydown",(event)=>{
     if(event.key === "Enter"){
        event.preventDefault();
        btn_send.click();
    }
});

const btn_send=document.querySelector(".btn-message");
btn_send.addEventListener('click',()=>{
    console.log("Button clicked");
    if(!message.value.trim()){
       console.log("message is too sort");
       return;
       }
        console.log(message.value);

 
const msgDiv=document.createElement("div");
msgDiv.className= "p-3 rounded-4 bg-primary text-white align-self-end mb-2";
msgDiv.textContent=message.value;
chatBody.appendChild(msgDiv);
message.value="";
});

function submit_chat() {

    var message = $("#chat_input").val();

    $.ajax({
        url: "http://localhost:8080/chat",
        type: "POST",
        contentType: "application/json",
        data: JSON.stringify({
            
            userID: 1,
    groupID: 1,
    Message: message
        }),

        success: function(response) {
            console.log("Message saved successfully");

           
        },

        error: function(xhr, status, error) {
            console.error(error);
            alert("Error: " + error);
        }
    });
}*/

document.querySelector(".open-btn").addEventListener('click',openbtn);

document.getElementById("message-close-btn").addEventListener('click',close_btn_chatbox);

const message_area=document.querySelector(".input-group");
const message = document.querySelector(".form-control");
const usermessage=localStorage.getItem("userMessage");
const chatBody=document.getElementById("chat_history");

const base_url = 'http://localhost:8080/chat';

if(usermessage){
    const msgDiv= document.createElement("div");
    msgDiv.className="p-3 rounded-4 bg-primary text-white align-self-end mb-2";
    msgDiv.textContent=usermessage;
    //chatBody.appendChild(msgDiv);
}

function close_btn_chatbox(event) {
    console.log(event.type);
    console.log(event.target);
    document.querySelector(".message-box").style.display = "none";
    document.querySelector(".open-btn").style.display = "block";
}

function openbtn(event){
    console.log(event.target);
    console.log(event.type);
    document.querySelector(".message-box").style.display='block';
    document.querySelector(".open-btn").style.display = "none";
}

message_area.addEventListener("keydown",(event)=>{
     if(event.key === "Enter"){
        event.preventDefault();
        btn_send.click();
    }
});

const btn_send=document.querySelector(".btn-message");

btn_send.addEventListener('click',()=>{
    console.log("Button clicked");

    if(!message.value.trim()){
       console.log("message is too short");
       return;
    }

    const userMessage = message.value;

    console.log(userMessage);

    const msgDiv=document.createElement("div");
    msgDiv.className= "p-3 rounded-4 bg-primary text-white align-self-end mb-2";
    msgDiv.textContent=userMessage;
    chatBody.appendChild(msgDiv);

    submit_chat(userMessage);

    message.value="";
});

/*function submit_chat(userMessage) {

    console.log("submit_chat called:", userMessage);
alert("heladdChatlo");
    $.ajax({
        url: "http://localhost:8080/chat",
        type: "POST",
        contentType: "application/json",

        data: JSON.stringify({
            userID: 1,
            groupID: 1,
            Message: userMessage
        }),

        success: function(response) {
            console.log("Message saved successfully");
        },

        error: function(xhr, status, error) {
            console.error(error);
            alert("Error: " + error);
        }
    });
}*/
function submit_chat(userMessage) {
    $.ajax({
        url: "http://localhost:8080/response",
        type: "POST",
        contentType: "application/json",
        dataType: "text",
        data: JSON.stringify({
            userID: 1,
            groupID: 1,
            message: userMessage
        }),
        success: function(response) {
            const botDiv = document.createElement("div");
            botDiv.className = "d-flex align-items-end mb-3";
            const iconDiv = document.createElement("div");
            iconDiv.className = "me-2";
            const icon = document.createElement("i");
            icon.className = "fa-solid fa-robot fs-4";
            iconDiv.appendChild(icon);

            const responseDiv = document.createElement("div");
            responseDiv.className = "message-chat mt-2 p-1 rounded-2";
            responseDiv.textContent = response;

            botDiv.append(iconDiv, responseDiv);
            chatBody.appendChild(botDiv);
            chatBody.scrollTop = chatBody.scrollHeight;
        },
        error: function(xhr, status, error) {
            console.error(error);
            const errorDiv = document.createElement("div");
            errorDiv.className = "message-chat mt-2 p-1 rounded-2 text-danger";
            errorDiv.textContent = "Sorry, I couldn't get a response. Please try again.";
            chatBody.appendChild(errorDiv);
            chatBody.scrollTop = chatBody.scrollHeight;
        }
    });
}