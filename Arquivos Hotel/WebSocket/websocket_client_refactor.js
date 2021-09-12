/*
        PHBPlugin Websocket client v2.0
              By PHB - Pedro HB
            Discord: PedroHB#9569
        https://discord.gg/GZY3EQ3hEH
*/

/* Global Variables */
var PHBSettings = {};
var UserMenu;

/* Websocket Connection */
function connectWebSocket() {
    websocket = new WebSocket(PHBSettings.websocket_url);
    websocket.onopen = (evt) => { AuthenticatorCommand(); };
    websocket.onclose = (evt) => { onClose(evt) };
    websocket.onmessage = (evt) => { onMessage(evt) };
    websocket.onerror = (evt) => { onError(evt) };
}

function onError(evt) {
    if (PHBSettings.debug) console.log(`[${PHBSettings.texts.debug.types.error}] ${JSON.stringify(evt)}`);
}

function onClose(evt) {
    if (PHBSettings.debug) console.log(`[${PHBSettings.texts.debug.types.info}] ${PHBSettings.texts.debug.disconnected}`);
    setTimeout(function () { connectWebSocket(); }, 5000);
}

function sendMessage(message) {
    if (PHBSettings.debug) console.log(`[${PHBSettings.texts.debug.types.outgoing}] ${JSON.stringify(message)}`);
    websocket.send(JSON.stringify(message));
}

/* Websocket Command Handler */
function onMessage(evt) {
    if (PHBSettings.debug) console.log(`[${PHBSettings.texts.debug.types.incoming}] ${evt.data}`);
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
            console.log(`[${PHBSettings.texts.debug.types.error}] Unhandled incoming => ${evt.data}`);
            break;
    }
}

/* Create HTML Elements */
function createHtmlElements() {
    phbPlugin = document.createElement("div");
    phbPlugin.id = "PHBPlugin";
    phbPlugin.style.zIndex = 9999;
    /* RoomInfo Element */
    roomName = document.createElement("p");
    roomName.id = "roomName";
    roomId = document.createElement("p");
    roomId.id = "roomId";
    roomDiv = document.createElement("div");
    roomDiv.id = "roomInfo";
    roomDiv.appendChild(roomName);
    roomDiv.appendChild(roomId);
    phbPlugin.appendChild(roomDiv);
    /* Edit Items Div */
    divEditItem = document.createElement("div");
    divEditItem.id = "PHBPlugin-editItem";
    phbPlugin.appendChild(divEditItem);
    /* Youtube Player Div */
    divYoutubePlayer = document.createElement("div");
    divYoutubePlayer.id = "PHBPlugin-YoutubePlayer";
    phbPlugin.appendChild(divYoutubePlayer);
    /* Twitch Player Div */
    divTwitchPlayer = document.createElement("div");
    divTwitchPlayer.id = "PHBPlugin-TwitchPlayer";
    phbPlugin.appendChild(divTwitchPlayer);
    /* Image Container Div */
    divImageContainer = document.createElement("div");
    divImageContainer.id = "PHBPlugin-ImageContainer";
    phbPlugin.appendChild(divImageContainer);
    /* PH Player Div */
    divPHPlayer = document.createElement("div");
    divPHPlayer.id = "PHBPlugin-PHPlayer";
    phbPlugin.appendChild(divPHPlayer);
    /* XV Player Div */
    divXvPlayer = document.createElement("div");
    divXvPlayer.id = "PHBPlugin-XvPlayer";
    phbPlugin.appendChild(divXvPlayer);
    /* Spotify Player Div */
    divSpotifyPlayer = document.createElement("div");
    divSpotifyPlayer.id = "PHBPlugin-SpotifyPlayer";
    phbPlugin.appendChild(divSpotifyPlayer);
    /* Notification Container Div */
    divNotification = document.createElement("div");
    divNotification.id = "PHBPlugin-Notifications";
    divNotification.style.display = "block";
    divNotification.style.top = "68px";
    divNotification.style.zIndex = "99999px";
    phbPlugin.appendChild(divNotification);
    /* EventAlert Container Div */
    divEventAlert = document.createElement("div");
    divEventAlert.id = "PHBPlugin-EventAlert";
    phbPlugin.appendChild(divEventAlert);
    /* YoutubeTV Container Div */
    divYoutubeTv = document.createElement("div");
    divYoutubeTv.id = "PHBPlugin-YoutubeTV";
    divYoutubeTv.style.display = "none";
    illuminabox = document.createElement("div");
    illuminabox.style.width = "746px";
    illuminaboxtitle = document.createElement("div");
    illuminaboxtitle.classList.add("illumina-box-title");
    illuminaboxtitle.innerHTML = "&nbsp;";
    closebutton = document.createElement("div");
    closebutton.classList.add("illumina-button-close");
    closebutton.onclick = closeYoutubeTv();
    youtubeFrame = document.createElement("div");
    youtubeFrame.classList.add("youtube_frame");
    youtubeFrame.id = "youtube_frame";
    fundosemvideo = document.createElement("div");
    fundosemvideo.id = "fundo_sem_video";
    centerSelecione = document.createElement("center");
    centerSelecione.style.paddingTop = "34%";
    centerSelecione.style.color = "white";
    centerSelecione.innerText = "Selecione um vídeo para assistir";
    list = document.createElement("div");
    list.classList.add("list_musica");
    scrolltext = document.createElement("div");
    scrolltext.classList.add("scrollbar_txt");
    scrolltext.id = "lista_videos";
    list.appendChild(scrolltext);
    fundosemvideo.appendChild(centerSelecione);
    youtubeFrame.appendChild(fundosemvideo);
    illuminabox.appendChild(closebutton);
    illuminabox.appendChild(illuminaboxtitle);
    illuminabox.appendChild(youtubeFrame);
    illuminabox.appendChild(list);
    divYoutubeTv.appendChild(illuminabox);
    phbPlugin.appendChild(divYoutubeTv);

    UserMenu = document.createElement("div");
    UserMenu.style.fontFamily = "normal";
    UserMenu.style.display = "";
    UserMenu.style.color = "black";
    UserMenu.id = "PHBPluginUserInteractionMenu";
    phbPlugin.appendChild(UserMenu);

    /* Append to Page */
    document.body.appendChild(phbPlugin);
}

function closeYoutubeTv() {

}

window.addEventListener("load", () => {
    /* CSS And JS */
    jQueryAppend = document.createElement("script");
    jQueryAppend.src = "https://code.jquery.com/jquery-1.12.4.js";
    jQueryAppend.type = "text/javascript";
    document.head.appendChild(jQueryAppend);
    jQueryUiAppend = document.createElement("script");
    jQueryUiAppend.src = "https://code.jquery.com/ui/1.12.1/jquery-ui.js";
    jQueryUiAppend.type = "text/javascript";
    document.head.appendChild(jQueryUiAppend);
    pluginStyle = document.createElement("link");
    pluginStyle.href = "/phb_sockets/box.css";
    pluginStyle.rel = "stylesheet";
    pluginStyle.type = "text/css";
    document.head.appendChild(pluginStyle);
    console.log("\n\n########  ##     ## ########  ########  ##       ##     ##  ######   #### ##    ##\n##     ## ##     ## ##     ## ##     ## ##       ##     ## ##    ##   ##  ###   ##\n##     ## ##     ## ##     ## ##     ## ##       ##     ## ##         ##  ####  ##\n########  ######### ########  ########  ##       ##     ## ##   ####  ##  ## ## ##\n##        ##     ## ##     ## ##        ##       ##     ## ##    ##   ##  ##  ####\n##        ##     ## ##     ## ##        ##       ##     ## ##    ##   ##  ##   ###\n##        ##     ## ########  ##        ########  #######   ######   #### ##    ##\n\nThanks to use PHBPlugin.\nTo buy this plugin access https://phb.services or https://discord.gg/GZY3EQ3hEH\n\n");
    setTimeout(() => {
        $.ajax({ url: PHBPluginConfig.configurationUrl, async: false, dataType: 'json', success: (data) => { PHBSettings = data; } });
        connectWebSocket();
        createHtmlElements();
    }, 3500);
}, false);

/* Commands */
function KissUserCommand(username) {
    sendMessage({ header: "user_beijar", data: { "username": username } });
}

function SlimeUserCommand(username) {
    sendMessage({ header: "user_slime", data: { "username": username } });
}

function PullUserCommand(username) {
    sendMessage({ header: "user_puxar", data: { "username": username } });
}

function PushUserCommand(username) {
    sendMessage({ header: "user_empurrar", data: { "username": username } });
}

function HugUserCommand(username) {
    sendMessage({ header: "user_abracar", data: { "username": username } });
}

function BombUserCommand(username) {
    sendMessage({ header: "user_explodir", data: { "username": username } });
}

function SexUserCommand(username) {
    sendMessage({ header: "user_sexo", data: { "username": username } });
}

function AuthenticatorCommand() {
    if (PHBSettings.debug) console.log(`[${PHBSettings.texts.debug.types.info}] ${PHBSettings.texts.debug.connected}`);
    sendMessage({ header: "sso", data: { "ticket": PHBPluginConfig.sso } });
}

function PongCommand() {
    sendMessage({ header: "pong", data: { message: "" } });
}

function HelloWorldCommand(data) {

}

function EventAlertCommand(data) {

}

function VideoCommand(data) {
    switch (data.tipo) {
        case "youtube":
            OpenYoutubeVideoCommand(data);
            break;
        case "twitch":
            OpenTwitchVideoCommand(data);
            break;
        case "xvideos":
            OpenXvideosVideoCommand(data);
            break;
        case "pornhub":
            OpenPornhubVideoCommand(data);
            break;
        case "facebook":
            OpenFacebookVideoCommand(data);
            break;
        default:
            console.log(`Video provider not found: ${data.tipo}`);
            break;
    }
}

function OpenYoutubeVideoCommand(data) {
    document.getElementById("PHBPlugin-YoutubePlayer").innerHTML = "";
    VideoContainer = document.createElement("div");
    VideoContainer.classList.add("illumina-box");
    VideoContainer.classList.add("center");
    VideoContainer.classList.add("ui-draggable");
    VideoContainer.classList.add("ui-draggable-handle");
    VideoContainer.style.zIndex = 9999;
    VideoContainer.style.left = "631px";
    VideoContainer.style.top = "304px";
    VideoContainer.id = "PHBYTContainer";
    ContainerTitle = document.createElement("div");
    ContainerTitle.classList.add("illumina-box-title");
    ContainerTitle.innerHTML = "&nbsp;";
    VideoContainer.appendChild(ContainerTitle);
    RemoveVideo = document.createElement("div");
    RemoveVideo.classList.add("illumina-button-close");
    RemoveVideo.onclick = () => {
        document.getElementById("PHBPlugin-YoutubePlayer").innerHTML = "";
    }
    VideoContainer.appendChild(RemoveVideo);
    IframeTag = document.createElement("iframe");
    IframeTag.width = 640;
    IframeTag.height = 360;
    IframeTag.frameborder = 0;
    IframeTag.src = `https://www.youtube.com/embed/${data.id}?autoplay=1&origin=${location.hostname}`;
    VideoContainer.appendChild(IframeTag);
    document.getElementById("PHBPlugin-YoutubePlayer").appendChild(VideoContainer);
    $("#PHBYTContainer").draggable({ containment: "window" });
}

function OpenTwitchVideoCommand(data) {
    document.getElementById("PHBPlugin-TwitchPlayer").innerHTML = "";
    VideoContainer = document.createElement("div");
    VideoContainer.classList.add("illumina-box");
    VideoContainer.classList.add("center");
    VideoContainer.classList.add("ui-draggable");
    VideoContainer.classList.add("ui-draggable-handle");
    VideoContainer.style.zIndex = 9999;
    VideoContainer.style.left = "631px";
    VideoContainer.style.top = "304px";
    VideoContainer.id = "PHBTWContainer";
    ContainerTitle = document.createElement("div");
    ContainerTitle.classList.add("illumina-box-title");
    ContainerTitle.innerHTML = "&nbsp;";
    VideoContainer.appendChild(ContainerTitle);
    RemoveVideo = document.createElement("div");
    RemoveVideo.classList.add("illumina-button-close");
    RemoveVideo.onclick = () => {
        document.getElementById("PHBPlugin-TwitchPlayer").innerHTML = "";
    }
    VideoContainer.appendChild(RemoveVideo);
    IframeTag = document.createElement("iframe");
    IframeTag.width = 640;
    IframeTag.height = 360;
    IframeTag.frameborder = 0;
    IframeTag.src = `https://player.twitch.tv/?channel=${data.id}&parent=${location.hostname}`;
    VideoContainer.appendChild(IframeTag);
    document.getElementById("PHBPlugin-TwitchPlayer").appendChild(VideoContainer);
    $("#PHBTWContainer").draggable({ containment: "window" });
}

function OpenXvideosVideoCommand(data) {
    document.getElementById("PHBPlugin-XvPlayer").innerHTML = "";
    VideoContainer = document.createElement("div");
    VideoContainer.classList.add("illumina-box");
    VideoContainer.classList.add("center");
    VideoContainer.classList.add("ui-draggable");
    VideoContainer.classList.add("ui-draggable-handle");
    VideoContainer.style.zIndex = 9999;
    VideoContainer.style.left = "631px";
    VideoContainer.style.top = "304px";
    VideoContainer.id = "PHBXVContainer";
    ContainerTitle = document.createElement("div");
    ContainerTitle.classList.add("illumina-box-title");
    ContainerTitle.innerHTML = "&nbsp;";
    VideoContainer.appendChild(ContainerTitle);
    RemoveVideo = document.createElement("div");
    RemoveVideo.classList.add("illumina-button-close");
    RemoveVideo.onclick = () => {
        document.getElementById("PHBPlugin-XvPlayer").innerHTML = "";
    }
    VideoContainer.appendChild(RemoveVideo);
    IframeTag = document.createElement("iframe");
    IframeTag.width = 640;
    IframeTag.height = 360;
    IframeTag.frameborder = 0;
    IframeTag.src = `https://www.xvideos.com/embedframe/${data.id}`;
    VideoContainer.appendChild(IframeTag);
    document.getElementById("PHBPlugin-XvPlayer").appendChild(VideoContainer);
    $("#PHBXVContainer").draggable({ containment: "window" });
}

function OpenPornhubVideoCommand(data) {
    document.getElementById("PHBPlugin-PHPlayer").innerHTML = "";
    VideoContainer = document.createElement("div");
    VideoContainer.classList.add("illumina-box");
    VideoContainer.classList.add("center");
    VideoContainer.classList.add("ui-draggable");
    VideoContainer.classList.add("ui-draggable-handle");
    VideoContainer.style.zIndex = 9999;
    VideoContainer.style.left = "631px";
    VideoContainer.style.top = "304px";
    VideoContainer.id = "PHBPHContainer";
    ContainerTitle = document.createElement("div");
    ContainerTitle.classList.add("illumina-box-title");
    ContainerTitle.innerHTML = "&nbsp;";
    VideoContainer.appendChild(ContainerTitle);
    RemoveVideo = document.createElement("div");
    RemoveVideo.classList.add("illumina-button-close");
    RemoveVideo.onclick = () => {
        document.getElementById("PHBPlugin-PHPlayer").innerHTML = "";
    }
    VideoContainer.appendChild(RemoveVideo);
    IframeTag = document.createElement("iframe");
    IframeTag.width = 640;
    IframeTag.height = 360;
    IframeTag.frameborder = 0;
    IframeTag.src = `https://www.pornhub.com/embed/${data.id}`;
    VideoContainer.appendChild(IframeTag);
    document.getElementById("PHBPlugin-PHPlayer").appendChild(VideoContainer);
    $("#PHBPHContainer").draggable({ containment: "window" });
}

function OpenFacebookVideoCommand(data) {

}

function UserInteractionCommand(data) {
    if (!PHBSettings.functions.interaction_user_menu) return;
    //if (data.me) return;

    isOpenButtons = true;

    ButtonsPHB = document.createElement("div");
    ButtonsPHB.classList.add("buttons");
    ButtonsPHB.id = "buttonsPHB";
    UserMenu.appendChild(ButtonsPHB);

    Close = document.createElement("div");
    Close.id = "close";
    CloseButton = document.createElement("div");
    CloseButton.id = "close-button";
    CloseButton.style.transform = "scaleX(-1)";
    CloseButton.addEventListener('click', function (event) {
        if (!isOpenButtons) {
            isOpenButtons = true;
            document.querySelector('.buttons').style.width = "50px";
            document.getElementById('close-button').style.transform = "scaleX(-1)";
        } else {
            isOpenButtons = false;
            document.querySelector('.buttons').style.width = "0px";
            document.getElementById('close-button').style.transform = "none";
        }
    });
    Close.appendChild(CloseButton);
    ButtonsPHB.appendChild(Close);

    /* Kiss Button */
    UserKiss = document.createElement("div");
    UserKiss.id = "user_kiss";
    UserKiss.classList.add("button");
    UserKiss.onclick = () => { KissUserCommand(data.username) };
    IconKiss = document.createElement("div");
    IconKiss.classList.add("icon");
    IconKiss.classList.add("beijar");
    UserKiss.appendChild(IconKiss);
    TooltipKiss = document.createElement("div");
    TooltipKiss.classList.add("tooltip");
    KissArrow = document.createElement("div");
    KissArrow.classList.add("arrow");
    TooltipKiss.appendChild(KissArrow);
    KissText = document.createElement("div");
    KissText.innerText = String(PHBSettings.texts.interactionMenu.kiss).replace("%username%", data.username);
    TooltipKiss.appendChild(KissText);
    UserKiss.appendChild(TooltipKiss);
    ButtonsPHB.appendChild(UserKiss);

    /* Slime Button */
    UserSlime = document.createElement("div");
    UserSlime.id = "user_slime";
    UserSlime.classList.add("button");
    UserSlime.onclick = () => { SlimeUserCommand(data.username) };
    IconSlime = document.createElement("div");
    IconSlime.classList.add("icon");
    IconSlime.classList.add("slime");
    UserSlime.appendChild(IconSlime);
    TooltipSlime = document.createElement("div");
    TooltipSlime.classList.add("tooltip");
    SlimeArrow = document.createElement("div");
    SlimeArrow.classList.add("arrow");
    TooltipSlime.appendChild(SlimeArrow);
    SlimeText = document.createElement("div");
    SlimeText.innerText = String(PHBSettings.texts.interactionMenu.slime).replace("%username%", data.username);
    TooltipSlime.appendChild(SlimeText);
    UserSlime.appendChild(TooltipSlime);
    ButtonsPHB.appendChild(UserSlime);

    /* Pull Button */
    UserPull = document.createElement("div");
    UserPull.id = "user_Pull";
    UserPull.classList.add("button");
    UserPull.onclick = () => { PullUserCommand(data.username) };
    IconPull = document.createElement("div");
    IconPull.classList.add("icon");
    IconPull.classList.add("puxar");
    UserPull.appendChild(IconPull);
    TooltipPull = document.createElement("div");
    TooltipPull.classList.add("tooltip");
    PullArrow = document.createElement("div");
    PullArrow.classList.add("arrow");
    TooltipPull.appendChild(PullArrow);
    PullText = document.createElement("div");
    PullText.innerText = String(PHBSettings.texts.interactionMenu.pull).replace("%username%", data.username);
    TooltipPull.appendChild(PullText);
    UserPull.appendChild(TooltipPull);
    ButtonsPHB.appendChild(UserPull);

    /* Push Button */
    UserPush = document.createElement("div");
    UserPush.id = "user_Push";
    UserPush.classList.add("button");
    UserPush.onclick = () => { PushUserCommand(data.username) };
    IconPush = document.createElement("div");
    IconPush.classList.add("icon");
    IconPush.classList.add("empurrar");
    UserPush.appendChild(IconPush);
    TooltipPush = document.createElement("div");
    TooltipPush.classList.add("tooltip");
    PushArrow = document.createElement("div");
    PushArrow.classList.add("arrow");
    TooltipPush.appendChild(PushArrow);
    PushText = document.createElement("div");
    PushText.innerText = String(PHBSettings.texts.interactionMenu.push).replace("%username%", data.username);
    TooltipPush.appendChild(PushText);
    UserPush.appendChild(TooltipPush);
    ButtonsPHB.appendChild(UserPush);

    /* Hug Button */
    UserHug = document.createElement("div");
    UserHug.id = "user_Hug";
    UserHug.classList.add("button");
    UserHug.onclick = () => { HugUserCommand(data.username) };
    IconHug = document.createElement("div");
    IconHug.classList.add("icon");
    IconHug.classList.add("abracar");
    UserHug.appendChild(IconHug);
    TooltipHug = document.createElement("div");
    TooltipHug.classList.add("tooltip");
    HugArrow = document.createElement("div");
    HugArrow.classList.add("arrow");
    TooltipHug.appendChild(HugArrow);
    HugText = document.createElement("div");
    HugText.innerText = String(PHBSettings.texts.interactionMenu.hug).replace("%username%", data.username);
    TooltipHug.appendChild(HugText);
    UserHug.appendChild(TooltipHug);
    ButtonsPHB.appendChild(UserHug);

    /* Bomb Button */
    UserBomb = document.createElement("div");
    UserBomb.id = "user_Bomb";
    UserBomb.classList.add("button");
    UserBomb.onclick = () => { BombUserCommand(data.username) };
    IconBomb = document.createElement("div");
    IconBomb.classList.add("icon");
    IconBomb.classList.add("explodir");
    UserBomb.appendChild(IconBomb);
    TooltipBomb = document.createElement("div");
    TooltipBomb.classList.add("tooltip");
    BombArrow = document.createElement("div");
    BombArrow.classList.add("arrow");
    TooltipBomb.appendChild(BombArrow);
    BombText = document.createElement("div");
    BombText.innerText = String(PHBSettings.texts.interactionMenu.bomb).replace("%username%", data.username);
    TooltipBomb.appendChild(BombText);
    UserBomb.appendChild(TooltipBomb);
    ButtonsPHB.appendChild(UserBomb);

    /* Sex Button */
    UserSex = document.createElement("div");
    UserSex.id = "user_Sex";
    UserSex.classList.add("button");
    UserSex.onclick = () => { SexUserCommand(data.username) };
    IconSex = document.createElement("div");
    IconSex.classList.add("icon");
    IconSex.classList.add("sexo");
    UserSex.appendChild(IconSex);
    TooltipSex = document.createElement("div");
    TooltipSex.classList.add("tooltip");
    SexArrow = document.createElement("div");
    SexArrow.classList.add("arrow");
    TooltipSex.appendChild(SexArrow);
    SexText = document.createElement("div");
    SexText.innerText = String(PHBSettings.texts.interactionMenu.sex).replace("%username%", data.username);
    TooltipSex.appendChild(SexText);
    UserSex.appendChild(TooltipSex);
    ButtonsPHB.appendChild(UserSex);

    document.getElementById("PHBPluginUserInteractionMenu").innerHTML = "";
    document.getElementById("PHBPluginUserInteractionMenu").appendChild(ButtonsPHB);
}

function ImageCommand(data) {
    document.getElementById("PHBPlugin-ImageContainer").innerHTML = "";
    ImageContainer = document.createElement("div");
    ImageContainer.classList.add("illumina-box");
    ImageContainer.classList.add("center");
    ImageContainer.classList.add("ui-draggable");
    ImageContainer.classList.add("ui-draggable-handle");
    ImageContainer.style.zIndex = 9999;
    ImageContainer.style.left = "631px";
    ImageContainer.style.top = "304px";
    ImageContainer.id = "PHBImgContainer";
    ContainerTitle = document.createElement("div");
    ContainerTitle.classList.add("illumina-box-title");
    ContainerTitle.innerHTML = "&nbsp;";
    ImageContainer.appendChild(ContainerTitle);
    RemoveImage = document.createElement("div");
    RemoveImage.classList.add("illumina-button-close");
    RemoveImage.onclick = () => {
        document.getElementById("PHBPlugin-ImageContainer").innerHTML = "";
    }
    ImageContainer.appendChild(RemoveImage);
    ImgTag = document.createElement("img");
    ImgTag.style.maxHeight = "800px";
    ImgTag.style.maxWidth = "500px";
    ImgTag.src = data.link;
    ImageContainer.appendChild(ImgTag);
    document.getElementById("PHBPlugin-ImageContainer").appendChild(ImageContainer);
    $("#PHBImgContainer").draggable({ containment: "window" });
}

function CloseUserInteractionCommand() {
    document.getElementById("PHBPluginUserInteractionMenu").innerHTML = "";
}

function OpenYoutubeTvCommand() {

}