/*
        PHBPlugin Websocket client v2.0
              By PHB - Pedro HB
            Discord: PedroHB#9569
        https://discord.gg/GZY3EQ3hEH
*/

/* Import files  */
document.write("<script src=\"https://code.jquery.com/jquery-1.12.4.js\" type=\"text/javascript\"></script>");
document.write("<script src=\"https://code.jquery.com/ui/1.12.1/jquery-ui.js\" type=\"text/javascript\"></script>");
document.write("<link rel=\"stylesheet\" type=\"text/css\" href=\"/phbsockets/box.css\">");

/* Global Variables */
var PHBSettings;

/* Get Settings */
$.getJSON("configuration.json", function (json) {
    PHBSettings = json;
});

/* Websocket Connection */
function connectWebSocket() {
    websocket = new WebSocket(PHBSettings.websocket_url);
    websocket.onopen = function (evt) { onOpen(evt) };
    websocket.onclose = function (evt) { onClose(evt) };
    websocket.onmessage = function (evt) { onMessage(evt) };
    websocket.onerror = function (evt) { onError(evt) };
}

function onOpen(evt) {
    if (PHBSettings.debug) console.log(`[${PHBSettings.texts.debug.info}] ${PHBSettings.texts.debug.connected}`);
    doSend(JSON.stringify({ header: "sso", data: { "ticket": ssoticket } }));
}

function onClose(evt) {
    if (PHBSettings.debug) console.log(`[${PHBSettings.texts.debug.info}] ${PHBSettings.texts.debug.disconnected}`);
    setTimeout(function () { connectWebSocket(); }, 5000);
}

function sendMessage(message) {
    if (PHBSettings.debug) console.log(`[${PHBSettings.texts.debug.outgoing}] ${message}`);
    websocket.send(message);
}

/* Websocket Command Handler */
function onMessage(evt) {
    if (PHBSettings.debug) console.log(`[${PHBSettings.texts.debug.incoming}] ${evt.data}`);
    const evtParsed = JSON.parse(evt.data);
    switch (evtParsed.header) {
        case "ping":
            PongCommand();
            break;
        case "mencao":
            MentionCommand(evtParsed.data);
            break;
        case "event_alert":
            EventAlertCommand(evtParsed.data);
            break;
        case "video_phb":
            VideoCommand(evtParsed.data);
            break;
        case "helloworld":
            HelloWorldCommand(evtParsed.data);
            break;
        case "userclick":
            UserInteractionCommand(evtParsed.data);
            break;
        case "image_phb":
            ImageCommand(evtParsed.data);
            break;
        case "entryroom":
            CloseUserInteractionCommand();
            break;
        case "exit_room":
            CloseUserInteractionCommand();
            break;
        case "youtube_tv":
            OpenYoutubeTvCommand(evtParsed.data);
            break;
        default:
            console.log(`[${PHBSettings.texts.debug.error}] Unhandled incoming => ${evt.data}`);
            break;
    }
}

/* Create HTML Elements */
function createHtmlElements() {

    var phbPlugin = document.createElement("div");
    phbPlugin.id = "PHBPlugin";
    phbPlugin.style.zIndex = 9999;

    /* RoomInfo Element */
    var roomName = document.createElement("p");
    roomName.id = "roomName";
    var roomId = document.createElement("p");
    roomId.id = "roomId";
    var roomDiv = document.createElement("div");
    roomDiv.id = "roomInfo";
    roomDiv.appendChild(roomName);
    roomDiv.appendChild(roomId);
    phbPlugin.appendChild(roomDiv);

    /* Edit Items Div */
    var divEditItem = document.createElement("div");
    divEditItem.id = "PHBPlugin-editItem";
    phbPlugin.appendChild(divEditItem);

    /* Youtube Player Div */
    var divYoutubePlayer = document.createElement("div");
    divYoutubePlayer.id = "PHBPlugin-YoutubePlayer";
    phbPlugin.appendChild(divYoutubePlayer);

    /* Twitch Player Div */
    var divTwitchPlayer = document.createElement("div");
    divTwitchPlayer.id = "PHBPlugin-TwitchPlayer";
    phbPlugin.appendChild(divTwitchPlayer);

    /* Image Container Div */
    var divImageContainer = document.createElement("div");
    divImageContainer.id = "PHBPlugin-ImageContainer";
    phbPlugin.appendChild(divImageContainer);

    /* PH Player Div */
    var divPHPlayer = document.createElement("div");
    divPHPlayer.id = "PHBPlugin-PHPlayer";
    phbPlugin.appendChild(divPHPlayer);

    /* XV Player Div */
    var divXvPlayer = document.createElement("div");
    divXvPlayer.id = "PHBPlugin-XvPlayer";
    phbPlugin.appendChild(divXvPlayer);

    /* Spotify Player Div */
    var divSpotifyPlayer = document.createElement("div");
    divSpotifyPlayer.id = "PHBPlugin-SpotifyPlayer";
    phbPlugin.appendChild(divSpotifyPlayer);

    /* Notification Container Div */
    var divNotification = document.createElement("div");
    divNotification.id = "PHBPlugin-Notifications";
    phbPlugin.appendChild(divNotification);

    /* EventAlert Container Div */
    var divEventAlert = document.createElement("div");
    divEventAlert.id = "PHBPlugin-EventAlert";
    phbPlugin.appendChild(divEventAlert);

    /* YoutubeTV Container Div */
    var divYoutubeTv = document.createElement("div");
    divYoutubeTv.id = "PHBPlugin-YoutubeTV";

    var illuminabox = document.createElement("div");
    illuminabox.style.width = "746px";

    var illuminaboxtitle = document.createElement("div");
    illuminaboxtitle.innerHTML = "&nbsp;";

    var closebutton = document.createElement("div");
    closebutton.classList.add("illumina-button-close");
    closebutton.onclick = closeYoutubeTv();

    var youtubeFrame = document.createElement("div");
    youtubeFrame.classList.add("youtube_frame");
    youtubeFrame.id = "youtube_frame";

    var fundosemvideo = document.createElement("div");
    fundosemvideo.id = "fundo_sem_video";

    var centerSelecione = document.createElement("center");
    centerSelecione.style.paddingTop = "34%";
    centerSelecione.style.color = "white";
    centerSelecione.innerText = "Selecione um vídeo para assistir";

    var list = document.createElement("div");
    list.classList.add("list_musica");

    var scrolltext = document.createElement("div");
    scrolltext.classList.add("scrollbar_txt");
    scrolltext.id = "lista_videos";

    fundosemvideo.appendChild(centerSelecione);
    youtubeFrame.appendChild(fundosemvideo);
    illuminabox.appendChild(closebutton);
    illuminabox.appendChild(illuminaboxtitle);
    illuminabox.appendChild(youtubeFrame);
    illuminabox.appendChild(list);
    divYoutubeTv.appendChild(illuminabox);
    phbPlugin.appendChild(divYoutubeTv);

    /* Append to Page */
    document.body.appendChild(phbPlugin);
}
