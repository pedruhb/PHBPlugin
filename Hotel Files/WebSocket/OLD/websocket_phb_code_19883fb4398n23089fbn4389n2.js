/// by PHB - pedrohenriquebottoni@gmail.com - WPP 21998149241

/// Configs
var wsUri = "wss://wss.hubbiz.biz:8443";
//var wsUri = "ws://127.0.0.1:2087"; /// local
var debug = true;

// Users vars
var logado = false;
var userclicked = false;
var myusername = "";
var myrank = 0;
var effectidrank = 0;
var userclicked_username = "";
var userclicked_pronome = "";
var isOpenButtons = true;
var youtubevideoid = "";

/// Websocket manager
var jsonString;
function init() {
	connectWebSocket();
}

function connectWebSocket() {
	websocket = new WebSocket(wsUri);
	websocket.onopen = function (evt) { onOpen(evt) };
	websocket.onclose = function (evt) { onClose(evt) };
	websocket.onmessage = function (evt) { onMessage(evt) };
	websocket.onerror = function (evt) { onError(evt) };
}

function onOpen(evt) {
	if (debug) console.log("[EVENTO] Conectado ao servidor websocket.");
	doSend(JSON.stringify({ header: "sso", data: { "ticket": ssoticket } }));
}
function onClose(evt) {
	if (debug) console.log("[EVENTO] Você foi desconectado do servidor websocket, tentando reconectar novamente...");
	if (logado == false) {
		setTimeout(function () {
			connectWebSocket();
		}, 10000);
	}
	else
		connectWebSocket();
}

function onMessage(evt) {
	if (debug) console.log("[RECEBE] " + evt.data);
	obj = JSON.parse(evt.data);
	if (obj.header == "ping") {
		doSend('{"header":"pong","data":{"message":""}}');
	} else if (obj.header == "mencao") {
		notify(obj.data.quarto, obj.data.remetente, obj.data.mensagem)
	} else if (obj.header == "event_alert") {
		var Mensagem = escapeHtml(obj.data.evento);
		newAlert("https://grafx.me/images/1593310722.png", decode_utf8(obj.data.subtitulo), decode_utf8(Mensagem), decode_utf8(obj.data.titulo), obj.data.usuario, "Jogar", obj.data.roomid);
	} else if (obj.header == "video_phb") {
		if (obj.data.tipo == "youtube") {
			youtubevideoid = obj.data.id;
			YoutubeVideoExecutar();
		} else if (obj.data.tipo == "twitch") {
			TwitchVideoExecutar(obj.data.id);
		} else if (obj.data.tipo == "xvideos") {
			XvideosVideoExecutar(obj.data.id);
		} else if (obj.data.tipo == "pornhub") {
			PornhubVideoExecutar(obj.data.id);
		} else if (obj.data.tipo == "facebook") {
			FacebookVideo(obj.data.id);
		}
	} else if (obj.header == "helloworld") {

		logado = true;
		setTimeout(function () { openBienvenue(); }, 1000);
		myusername = obj.data.username;
		if (obj.data.username == "PHB")
			debug = true;
		myrank = obj.data.rank;
		effectidrank = obj.data.rank_effect;

		if (effectidrank == null || effectidrank == "" || effectidrank == 0) {
			document.getElementById("rankenable").style.display = 'none';
			document.getElementById("buttonsPHB").style.height = '191px';
		} else {
		}

	} else if (obj.header == "userclick") {
		if (obj.data.me == true) {
			closeUserMenu();
			return;
		}
		userclicked = true;
		userclicked_username = obj.data.username;
		if (obj.data.gender == "F")
			userclicked_pronome = "a";
		else
			userclicked_pronome = "o";
		showUserMenu(obj.data.username);
	} else if (obj.header == "image_phb") {
		AbrirImagem(obj.data.link);
	} else if (obj.header == "entryroom") {
		closeUserMenu();
	} else if (obj.header == "exit_room") {
		closeUserMenu();
	} else if (obj.header == "editar_item") {
		abrirEditarItem(obj.data);
	} else if (obj.header == "youtube_tv") {
		console.log(obj.data.playlist);
		playlist = JSON.parse(obj.data.playlist).phbplugin_video_data;
		var listaVideos = "";

		for (var i = 0; i < playlist.length; i++) {
			var video = playlist[i];
			listaVideos += '<div class="box_musica" style="cursor:pointer" title="Assistir vídeo" onclick="abreVideoTV(\'' + video.video_id + '\')"><p class="txt_1" style="margin-top: 0px;font-family: verdana; font-size: smaller; "><b>' + doTruncarStr(video.video_titulo, 30) + '</b><br><t class="txt_2">' + doTruncarStr(video.video_canal, 30) + '</t></p></div>';
		}

		abretv();
		document.getElementById("lista_videos").innerHTML = listaVideos;

	} else if (obj.header == "youtube_music") {
		AbrirYoutubeMusica(obj.data.video_id, obj.data.titulo);
	}
}
function onError(evt) {
	if (debug) console.log("[ERROR] " + evt.data);
}
function doSend(message) {
	if (debug) console.log("[ENVIA] " + message);
	websocket.send(message);
}
window.addEventListener("load", init, false);

/// Funções úteis 
function doTruncarStr(str, size) {
	if (str == undefined || str == 'undefined' || str == '' || size == undefined || size == 'undefined' || size == '') {
		return str;
	}
	var shortText = str;
	if (str.length >= size + 3) {
		shortText = str.substring(0, size).concat('...');
	}
	return shortText;
}

/// Botões user
function SendWSUserBeijar() {
	doSend(JSON.stringify({ header: "user_beijar", data: { "username": userclicked_username } }));
}
function SendWSUserAbracar() {
	doSend(JSON.stringify({ header: "user_abracar", data: { "username": userclicked_username } }));
}
function SendWSUserSlime() {
	doSend(JSON.stringify({ header: "user_slime", data: { "username": userclicked_username } }));
}
function SendWSUserSex() {
	//doSend(JSON.stringify({ header: "user_sexo", data: {"username": userclicked_username} }));
}
function SendWSUserEmpurrar() {
	doSend(JSON.stringify({ header: "user_empurrar", data: { "username": userclicked_username } }));
}
function SendWSUserPuxar() {
	doSend(JSON.stringify({ header: "user_puxar", data: { "username": userclicked_username } }));
}
function SendWSUserExplodir() {
	doSend(JSON.stringify({ header: "user_explodir", data: { "username": userclicked_username } }));
}
function SendWSUserRankEnable() {
	doSend(JSON.stringify({ header: "enable", data: { "id": effectidrank, time: "-1" } }));
}

function showUserMenu(username) {
	if (debug) console.log("[SHOW USER MENU] " + username);
	document.getElementById('usermenu').style.display = '';
	document.getElementById("beijar_text").innerHTML = "Beijar " + username;
	document.getElementById("abracar_text").innerHTML = "Abraçar " + username;
	document.getElementById("slime_text").innerHTML = "Jogar slime n" + userclicked_pronome + " " + username;
	//document.getElementById("sexo_text").innerHTML = "Sexo com "+userclicked_pronome+" "+username;
	document.getElementById("puxar_text").innerHTML = "Puxar " + username;
	document.getElementById("empurrar_text").innerHTML = "Empurrar " + username;
	document.getElementById("explodir_text").innerHTML = "Explodir " + username;
	document.getElementById("enable_text").innerHTML = "Ativar Efeito";
	isOpenButtons = true;
	document.querySelector('.buttons').style.width = "50px";
	document.getElementById('close-button').style.transform = "scaleX(-1)";
}

function checkselected(value) {
	if (value == 1)
		return "selected";
}

function SalvarItem() {
	event.preventDefault();
	var form = document.forms.editaritem;
	var elem = form.elements;
	var response = {
		header: "editar_item", data:
		{
			"id": elem.id.value,
			"sprite_id": elem.sprite_id.value,
			"public_name": elem.public_name.value,
			"item_name": elem.item_name.value,
			"type": elem.type.value,
			"width": elem.item_width.value,
			"length": elem.item_length.value,
			"stack_height": elem.stack_height.value,
			"allow_stack": elem.allow_stack.value,
			"allow_sit": elem.allow_sit.value,
			"allow_lay": elem.allow_lay.value,
			"allow_walk": elem.allow_walk.value,
			"allow_gift": elem.allow_gift.value,
			"allow_trade": elem.allow_trade.value,
			"allow_recycle": elem.allow_recycle.value,
			"allow_marketplace_sell": elem.allow_marketplace_sell.value,
			"allow_inventory_stack": elem.allow_inventory_stack.value,
			"interaction_type": elem.interaction_type.value,
			"interaction_modes_count": elem.interaction_modes_count.value,
			"vending_ids": elem.vending_ids.value,
			"multiheight": elem.multiheight.value,
			"customparams": elem.customparams.value,
			"effect_id_male": elem.effect_id_male.value,
			"effect_id_female": elem.effect_id_female.value,
			"clothing_on_walk": elem.clothing_on_walk.value
		}
	};
	doSend(JSON.stringify(response));
	removeEditar();
}
function abrirEditarItem(baseitem) {
	if (debug) console.log("[SHOW EDIT ITEM MENU] " + baseitem.id);
	document.getElementById("editar-item").innerHTML = "<div class=\"illumina-box ui-draggable ui-draggable-handle\" style=\"z-index: 999; left: 631px; top: 304px;\" id=\"editaritem\"><div class=\"illumina-box-title\">&nbsp;</div><div id=\"removeEditar\" onclick=\"removeEditar()\" class=\"illumina-button-close\"></div>" +
		'<form name="editaritem" id="editaritem" onsubmit="return SalvarItem()" method="post">' +
		"Id do item: <input type='number' name='id' value='" + baseitem.id + "' disabled><br>" +
		"Sprite ID: <input type='number' name='sprite_id' value='" + baseitem.sprite_id + "'><br>" +
		"Nome Público: <input name='public_name' value='" + baseitem.public_name + "'><br>" +
		"Nome Item: <input name='item_name' value='" + baseitem.item_name + "'><br>" +
		"Tipo: <input name='type' value='" + baseitem.type + "'><br>" +
		"Largura: <input type='number' name='item_width' value='" + baseitem.width + "'><br>" +
		"Comprimento: <input type='number' name='item_length' value='" + baseitem.length + "'><br>" +
		"Altura da pilha: <input name='stack_height' value='" + baseitem.stack_height + "'><br>" +
		"Pode empilhar: <select name='allow_stack'><option value='0'>Não</option><option value='1' " + checkselected(baseitem.allow_stack) + ">Sim</option></select><br>" +
		"Pode Sentar: <select name='allow_sit'><option value='0'>Não</option><option value='1' " + checkselected(baseitem.allow_sit) + ">Sim</option></select><br>" +
		"Pode Deitar: <select name='allow_lay'><option value='0'>Não</option><option value='1' " + checkselected(baseitem.allow_lay) + ">Sim</option></select><br>" +
		"Pode Andar:  <select name='allow_walk'><option value='0'>Não</option><option value='1' " + checkselected(baseitem.allow_walk) + ">Sim</option></select><br>" +
		"Pode Presentear: <select name='allow_gift'><option value='0'>Não</option><option value='1' " + checkselected(baseitem.allow_gift) + ">Sim</option></select><br>" +
		"Pode Trocar: <select name='allow_trade'><option value='0'>Não</option><option value='1' " + checkselected(baseitem.allow_trade) + ">Sim</option></select><br>" +
		"Pode Reciclar: <select name='allow_recycle'><option value='0'>Não</option><option value='1' " + checkselected(baseitem.allow_recycle) + ">Sim</option></select><br>" +
		"Pode Vender na feira: <select name='allow_marketplace_sell'><option value='0'>Não</option><option value='1' " + checkselected(baseitem.allow_marketplace_sell) + ">Sim</option></select><br>" +
		"Pode Juntar no Inv: <select name='allow_inventory_stack'><option value='0'>Não</option><option value='1' " + checkselected(baseitem.allow_inventory_stack) + ">Sim</option></select><br>" +
		"Interação: <input name='interaction_type' value='" + baseitem.interaction_type + "'><br>" +
		"Qnt de interações: <input name='interaction_modes_count' value='" + baseitem.interaction_modes_count + "'><br>" +
		"Handitem IDS: <input name='vending_ids' value='" + baseitem.vending_ids + "'><br>" +
		"Multi Height: <input name='multiheight' value='" + baseitem.multiheight + "'><br>" +
		"Parâmetros customs: <input name='customparams' value='" + baseitem.customparams + "'><br>" +
		"Efeito Homem: <input  type='number' name='effect_id_male' value='" + baseitem.effect_id_male + "'><br>" +
		"Efeito Mulher: <input  type='number' name='effect_id_female' value='" + baseitem.effect_id_female + "'><br>" +
		"clothing_on_walk: <input type='number' name='clothing_on_walk' value='" + baseitem.clothing_on_walk + "'>" +
		"<br><button >Salvar alterações</button><br></form>" +
		"</div>";
	$("#editaritem").draggable({ containment: "window" });
}

function closeUserMenu() {
	if (debug) console.log("[CLOSE USER MENU]");
	document.getElementById('usermenu').style.display = 'none';
}

addEventListener('keyup', function (event) {

	if (logado == false)
		return;

	var tecla = event.keyCode;
	if (tecla == 37) {
		// seta pra ESQUERDA
		doSend('{"header":"move_avatar","data":{"direction":"left"}}');
	} else if (tecla == 38) {
		// seta pra CIMA
		doSend('{"header":"move_avatar","data":{"direction":"up"}}');
	} else if (tecla == 39) {
		// seta pra DIREITA
		doSend('{"header":"move_avatar","data":{"direction":"right"}}');
	} else if (tecla == 40) {
		// seta pra BAIXO
		doSend('{"header":"move_avatar","data":{"direction":"down"}}');
	}
});

/// Funções 
function temflashkkk() {
}
function temflashnkkk() {
	setTimeout(func, 0);
	function func() {
		location.href = "/flash";
	}
}
function swfcarregada() {
	document.getElementById('textocarregamento').src = 'https://i.imgur.com/nhe7ryF.png';
}
function conectandoserver() {
	document.getElementById('textocarregamento').src = 'https://i.imgur.com/nhe7ryF.png';
}
function conectadophb() {
	document.getElementById('textocarregamento').src = 'https://i.imgur.com/dG7LnQr.png';
}
function openBienvenue() {
	$("#bienvenuealert").animate({ left: "0px" });
}
function closeBienvenue() {
	$("#bienvenuealert").animate({ left: "-1000px" });
	setTimeout(function () { $("#bienvenuealert").html(" ").hide(); }, 500);
}
function logoutphb() {
	window.location.href = "bye";
}
function YoutubeVideoExecutar() {
	document.getElementById("youtube-player").innerHTML = '<div class="illumina-box center ui-draggable ui-draggable-handle" style="z-index: 999; left: 631px; top: 304px;" id="youtubeplayer"><div class="illumina-box-title">&nbsp;</div><div id="removePlayer" onclick="removerplayer()" class="illumina-button-close"></div><iframe id="ytplayer" type="text/html" width="640" height="360"src="https://www.youtube.com/embed/' + youtubevideoid + '?autoplay=1&origin=https://grafx.me"</div>';
	$("#youtubeplayer").draggable({ containment: "window" });
}
function removerplayer() {
	document.getElementById("youtube-player").innerHTML = "";
}
var notifyC = 0;
var numberOfNotif = 0;
function escapeHtml(text) { var map = { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#039;' }; return text.replace(/[&<>"']/g, function (m) { return map[m]; }); }
function replaceAll(str, de, para) {
	var pos = str.indexOf(de);
	while (pos > -1) {
		str = str.replace(de, para);
		pos = str.indexOf(de);
	}
	return (str);
}
var notifyWriteFlood = true;
function notifyOpenWrite(id) {
	$(".notifyWrite-" + id).show();
}
function notifyCloseWrite(id) {
	$(".notifyWrite-" + id).hide();
}
function notifyWrite(id, username) {
	if (notifyWriteFlood) {
		notifyWriteFlood = false;
		var value = $(".notifyArea-" + id).val();
		if (value.length > 0) {
			hideNotif(id);
			doSend(JSON.stringify({ header: "responder_user", data: { "username": username, "text": value } }));
		}
		setTimeout(function () {
			notifyWriteFlood = true;
		}, 1000);
	}
}
function notify(roomId, username, text) {
	$("#notifcontainer").show();
	if (numberOfNotif == 0 || numberOfNotif == null || numberOfNotif < 1) {
		$("#notifcontainer").prepend('<div onclick="closeAllNotif()" id="ntf6">Fechar tudo</div>');
	}
	if (roomId !== null && myusername != username) {
		$("#notifcontainer").prepend(
			'<div id="notify-' + notifyC + '" class="notifelement">' +
			'<div id="ntf1">' +
			'<div id="ntf2"></div>' +
			'<div id="ntf3"> <u style="text-decoration: none;">' + username + '</u></div>' +
			'</div>' +
			'<div id="ntf4">' + escapeHtml(text) + '</div>' +
			'<div onclick="hideNotif(\'' + notifyC + '\');" style="height: 18px;width: 5px;background: #ec2f26;" id="ntf5">' +
			'<div id="ntf7"></div>' +
			'</div>' +
			'<div style="right: 49px;width: 3px;height: 18px;" onclick="ir(\'' + roomId + '\');hideNotif(\'' + notifyC + '\')" id="ntf5">' +
			'<div id="ntf8"></div>' +
			'</div>' +
			'<div onclick="responder(\'' + username + '\', ' + notifyC + ');" id="ntf9">' +
			'<div id="ntf10"></div>' +
			'<div id="ntf11">Responder</div>' +
			'</div>' +
			'<div class="notifyWrite-' + notifyC + '" id="ntf12">' +
			'<textarea class="notifyArea-' + notifyC + '" maxlength="100" placeholder="Sua mensagem..." id="ntf13"></textarea>' +
			'<div style="right: 10px;" onclick="notifyWrite(\'' + notifyC + '\',\'' + username + '\')" id="ntf5"> Enviar </div>' +
			'<div style="right: 95px;" onclick="notifyCloseWrite(\'' + notifyC + '\')" id="ntf5"> Anular </div>' +
			'</div>' +
			'</div>'
		);
	} else if (roomId !== null && myusername == username) {
		username = "Você";
		$("#notifcontainer").prepend(
			'<div id="notify-' + notifyC + '" class="notifelement">' +
			'<div id="ntf1">' +
			'<div id="ntf2"></div>' +
			'<div id="ntf3"> <u style="text-decoration: none;">' + username + '</u></div>' +
			'</div>' +
			'<div id="ntf4">' + escapeHtml(text) + '</div>' +
			'<div onclick="hideNotif(\'' + notifyC + '\');" style="height: 18px;width: 5px;background: #ec2f26;" id="ntf5">' +
			'<div id="ntf7"></div>' +
			'</div>' +
			'<div class="notifyWrite-' + notifyC + '" id="ntf12">' +
			'<textarea class="notifyArea-' + notifyC + '" maxlength="100" placeholder="Sua mensagem..." id="ntf13"></textarea>' +
			'<div style="right: 10px;" onclick="notifyWrite(\'' + notifyC + '\',\'' + username + '\')" id="ntf5"> Enviar </div>' +
			'<div style="right: 95px;" onclick="notifyCloseWrite(\'' + notifyC + '\')" id="ntf5"> Anular </div>' +
			'</div>' +
			'</div>'
		);
	} else {
		$("#notifcontainer").prepend('<div id="notify-' + notifyC + '" class="notifelement">\n' +
			'            <div id="ntf1">\n' +
			'                <div id="ntf2"></div>\n' +
			'                <div id="ntf3"><u style="text-decoration: none;">' + username + '</u></div>\n' +
			'            </div>\n' +
			'            <div id="ntf4">\n' +
			'                ' + escapeHtml(text) + '\n' +
			'            </div>\n' +
			'\n' +
			'            <div onclick="hideNotif(' + notifyC + ');" id="ntf5">\n' +
			'                Fechar' +
			'            </div>\n' +
			'        </div>');
	}

	var x = $("#notify-" + notifyC);
	x.animate({ left: "20px" }, 300);
	var height = x.height() + 60;
	if (notifyC > 0) {
		$(".notifelement").each(function () {
			if ($(this).attr('id') !== "notify-" + notifyC) {
				$(this).animate({ top: "+=" + height + "px" }, 250);
			}
		});
	}
	notifyC++;
	numberOfNotif++;
}
function hideNotif(id) {
	var x = $("#notify-" + id);
	var height = x.height() + 60;
	x.remove();
	$(".notifelement").each(function () {
		var txt = $(this).attr('id');
		var numb = txt.match(/\d/g);
		numb = numb.join("");
		if (numb < id) {
			$(this).animate({ top: "-=" + height + "px" }, 250);
		}
	});
	if (numberOfNotif === 1) {
		closeAllNotif();
	} else {
		numberOfNotif--;
	}
}
function closeAllNotif() { numberOfNotif = 0; document.getElementById("notifcontainer").innerHTML = ""; }
function decode_utf8(s) {
	try {
		return decodeURIComponent(escape(s));
	}
	catch (err) {
		return s;
	}
}
var alerte = 0;

function newAlert(e, n, a, t, o, l, s) {

	if (typeof a === "undefined" || typeof a === undefined || a === "undefined") {
		a = "Information importante";
	}

	alerte++;

	$("#listalerte").append(
		' <div class="hotelalerte' + alerte + '" id="hotel13">\n ' +
		' <div class="alertebody' + alerte + '" id="hotel14">\n  ' +
		' <div id="hotel15">\n' +
		' <div id="hotel16"></div>\n  ' +
		' </div>\n ' +
		' <div id="hotel17">\n' + t + '\n</div>\n' +
		' <div id="hotel18">\n ' + o + '\n</div>\n ' +
		' <div id="hotel19">\n                       ' +
		' <img style="margin-top: 10px;" src="https://grafx.me/avatar_image.php?user=' + o + '&headonly=1&head_direction=4"/>\n ' +
		' </div>\n                    ' +
		' <div class="alerteimg' + alerte + '" id="hotel20">\n ' +
		' <img src="' + e + '"/>\n ' +
		' </div>\n ' +
		' <div id="hotel21">' + a + '</div>' +
		' <div id="hotel22"><div id="hotel22x">' + n + "<br>" +
		' Para desativar/ativar o nitro use :nitrar</div>' +
		' <div id="hotel23">\n' +
		' <div onclick=\'closeAlert("' + alerte + '")\' id="hotel24">\n Recusar\n' +
		' </div>\n ' +
		' <div onclick=\'ir(' + s + ');closeAlert("' + alerte + '")\' id="hotel25">\n ' + l + ' \n</div>\n ' +
		' </div></div>\n\n                ' +
		' </div>\n ' +
		' </div>');
	$(".hotelalerte" + alerte).fadeIn(500);
	$(".alerteimg" + alerte).animate({ left: "31px" }, 800);
	$(".alertebody" + alerte).animate({ "margin-left": "-295px" }, 500);
	closeAlert2(alerte);
}

function closeAlert(e) { var n = $(".hotelalerte" + e); n.animate({ left: "-700px" }), setTimeout(function () { n.fadeOut(500).remove() }, 1500) }

function closeAlert2(e) {
	setTimeout(function () {
		var n = $(".hotelalerte" + e); n.animate({ left: "-700px" }), setTimeout(function () { n.fadeOut(500).remove() }, 1500)
	}, 10000);
}

function TwitchVideoExecutar(id) {
	document.getElementById("twitch-player").innerHTML = "<div class=\"illumina-box center ui-draggable ui-draggable-handle\" style=\"z-index: 999; left: 631px; top: 304px;\" id=\"twitchplayer\"><div class=\"illumina-box-title\">&nbsp;</div><div id=\"removetwitch\" onclick=\"removetwitch()\" class=\"illumina-button-close\"></div><iframe src=\"https://player.twitch.tv/?channel=" + id + "\" frameborder=\"0\" allowfullscreen=\"true\" scrolling=\"no\" width=\"480\" height=\"270\"></iframe></div>";
	$("#twitchplayer").draggable({ containment: "window" });
}
function XvideosVideoExecutar(id) {
	document.getElementById("xvideos-player").innerHTML = "<div class=\"illumina-box center ui-draggable ui-draggable-handle\" style=\"z-index: 999; left: 631px; top: 304px;\" id=\"xvideosplayer\"><div class=\"illumina-box-title\">&nbsp;</div><div id=\"removexvideos\" onclick=\"removexvideos()\" class=\"illumina-button-close\"></div><iframe src=\"https://www.xvideos.com/embedframe/" + id + "\" frameborder=\"0\" allowfullscreen=\"true\" scrolling=\"no\" width=\"480\" height=\"270\"></iframe></div>";
	$("#xvideosplayer").draggable({ containment: "window" });
}
function Spotify(id) {
	document.getElementById("spotify-player").innerHTML = "<div class=\"illumina-box center ui-draggable ui-draggable-handle\" style=\"z-index: 999; left: 631px; top: 304px;\" id=\"spotifyplayer\"><div class=\"illumina-box-title\">&nbsp;</div><div id=\"removespotify\" onclick=\"removespotify()\" class=\"illumina-button-close\"></div><iframe src=\"https://open.spotify.com/embed/" + id + "\" frameborder=\"0\" allowfullscreen=\"true\" scrolling=\"no\" width=\"480\" height=\"270\"></iframe></div>";
	$("#spotifyplayer").draggable({ containment: "window" });
}
function FacebookVideo(url) {
	document.getElementById("facebook-player").innerHTML = "<div class=\"illumina-box center ui-draggable ui-draggable-handle\" style=\"z-index: 999; left: 631px; top: 304px;\" id=\"facebookplayer\"><div class=\"illumina-box-title\">&nbsp;</div><div id=\"removefacebook\" onclick=\"removefacebook()\" class=\"illumina-button-close\"></div><iframe src=\"https://www.facebook.com/plugins/video.php?href=" + url + "&width=480&show_text=false&appId=464589677358108&height=270&autoplay=true\" frameborder=\"0\" allowfullscreen=\"true\" scrolling=\"no\" width=\"480\" height=\"270\"></iframe></div>";
	$("#facebookplayer").draggable({ containment: "window" });
}
function AbrirImagem(link) {
	document.getElementById("img-container").innerHTML = "<div class=\"illumina-box center ui-draggable ui-draggable-handle\" style=\"z-index: 999; left: 631px; top: 304px;\" id=\"imgcontainer\"><div class=\"illumina-box-title\">&nbsp;</div><div id=\"removeimage\" onclick=\"removeimage()\" class=\"illumina-button-close\"></div><img style=\"    max-height: 800px;max-width: 500px;\" src=\"" + link + "\"></div>";
	$("#imgcontainer").draggable({ containment: "window" });
}
function PornhubVideoExecutar(id) {
	document.getElementById("xvideos-player").innerHTML = "<div class=\"illumina-box center ui-draggable ui-draggable-handle\" style=\"z-index: 999; left: 631px; top: 304px;\" id=\"xvideosplayer\"><div class=\"illumina-box-title\">&nbsp;</div><div id=\"removexvideos\" onclick=\"removexvideos()\" class=\"illumina-button-close\"></div><iframe src=\"https://www.pornhub.com/embed/" + id + "\" frameborder=\"0\" allowfullscreen=\"true\" scrolling=\"no\" width=\"480\" height=\"270\"></iframe></div>";
	$("#xvideosplayer").draggable({ containment: "window" });
}
function removetwitch() {
	document.getElementById("twitch-player").innerHTML = "";
}
function removeimage() {
	document.getElementById("img-container").innerHTML = "";
}
function removexvideos() {
	document.getElementById("xvideos-player").innerHTML = "";
}
function removespotify() {
	document.getElementById("spotify-player").innerHTML = "";
}
function removeEditar() {
	document.getElementById("editar-item").innerHTML = "";
}
function removefacebook() {
	document.getElementById("facebook-player").innerHTML = "";
}
function fechatv() {
	document.getElementById("tv_youtube").style.display = "none";
	document.getElementById("youtube_frame").innerHTML = "";
}
function abretv(data) {
	document.getElementById("tv_youtube").style = "display: initial; position: relative; left: 640px; top: 329px;";
	document.getElementById("youtube_frame").innerHTML = '<div id="fundo_sem_video"><center style="padding-top: 33%;color: white;">Selecione um vídeo para assistir</center></div>';
	document.getElementById("lista_videos").innerHTML = data;
	$("#tv_youtube").draggable({ containment: "window" });

}
function abreVideoTV(id) {
	document.getElementById("youtube_frame").innerHTML = "<iframe class=\"youtube\" width=\"431\" height=\"302\" src=\"https://www.youtube.com/embed/" + id + "?autoplay=1\" allow=\"autoplay;\"></iframe>";
}
function abreVideoTVPorno(id) {
	document.getElementById("youtube_frame").innerHTML = "<iframe src=\"https://www.pornhub.com/embed/" + id + "\" frameborder=\"0\" width=\"431\" height=\"302\" scrolling=\"no\" allowfullscreen></iframe>";
}
function abreVideoTwitchTV(id) {
	document.getElementById("youtube_frame").innerHTML = "<iframe src=\"https://player.twitch.tv/?channel=" + id + "\" frameborder=\"0\" allowfullscreen=\"true\" scrolling=\"no\" height=\"302\" width=\"431\"></iframe>";
}
function abreVideoXvideosTV(id) {
	document.getElementById("youtube_frame").innerHTML = "<iframe src=\"https://www.xvideos.com/embedframe/" + id + "\" frameborder=\"0\" allowfullscreen=\"true\" scrolling=\"no\" height=\"302\" width=\"431\"></iframe>";
}
function responder(username, notif) {
	doSend(JSON.stringify({ header: "responder_mencao", data: { "user": username } }));
	hideNotif(notif)
}
function ir(roomid) {
	doSend(JSON.stringify({ header: "ir_quarto", data: { "roomid": roomid } }));
}
function AbrirYoutubeMusica(videoId, titulo) {
	if (debug) console.log("Abrindo vídeo " + titulo + " como música");
	document.getElementById("youtube-player").innerHTML = '<div class="illumina-box center ui-draggable ui-draggable-handle" style="z-index: 999; left: 631px; top: 304px;" id="youtubeplayer"><div class="illumina-box-title">&nbsp;</div><div id="removePlayer" onclick="removerplayer()" class="illumina-button-close"></div><embed src="http://www.youtube.com/v/'+videoId+'?autoplay=1" type="application/x-shockwave-flash" allowscriptaccess="always" allowfullscreen="false" width="350" height="100">></embed></div>';
	$("#youtubeplayer").draggable({ containment: "window" });
}