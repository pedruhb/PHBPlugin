package com.eu.habbo.phbplugin.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.CommandHandler;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.commands.CorNomeCommand;
import com.eu.habbo.phbplugin.commands.PrefixoCommand;
import com.eu.habbo.phbplugin.commands.PrefixoCorCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadTexts {
    private static final Logger LOGGER = LoggerFactory.getLogger(PHBPlugin.class);

    public static void loadTexts() {
        try {
            LOGGER.info("[PHB Plugin] - Carregando textos...");

            Emulator.getTexts().register("commands.description.cmd_slime", ":slime <username>");
            Emulator.getTexts().register("fun.cmd_slime.keys", "slime;slimed;goop;nickelodeon");
            Emulator.getTexts().register("fun.cmd_slime.throws", "* Throws slime at %username%s direction *");
            Emulator.getTexts().register("fun.cmd_slime.missed", "* Missed %username%s face *");
            Emulator.getTexts().register("fun.cmd_slime.slimed", "* Gets covered in slime by %username% *");

            Emulator.getTexts().register("commands.description.cmd_hug", ":hug <username>");
            Emulator.getTexts().register("fun.cmd_hug.keys", "hug;cuddle");
            Emulator.getTexts().register("fun.hugmessages.huggedperson", "* Gets a warm hug from %hugger% *");
            Emulator.getTexts().register("fun.hugmessages.hugger", "* Hugs %huggedperson% tightly *");
            Emulator.getTexts().register("fun.hugmessages.tofar", "%huggedperson% is too far to hug. Get a bit closer and try again!");

            Emulator.getTexts().register("commands.description.cmd_nuke", ":nuke <username>");
            Emulator.getTexts().register("fun.cmd_nuke.keys", "nuke;nade;grenade;explode;boom");
            Emulator.getTexts().register("fun.nuke.self", "You can't nuke yourself, silly!");
            Emulator.getTexts().register("fun.nuke.action", "* Launches nuke towards %username% *");
            Emulator.getTexts().register("fun.nuke.nuked", "* %username% gets obliterated *");

            Emulator.getTexts().register("commands.description.cmd_afk", ":afk");
            Emulator.getTexts().register("fun.cmd_afk.keys", "brb;afk;");
            Emulator.getTexts().register("fun.cmd_afk.afk", "* %username% is now AFK! *");
            Emulator.getTexts().register("fun.cmd_afk.back", "* %username% is now back! *");
            Emulator.getTexts().register("fun.cmd_afk.time", "* %username% has now been away for %time% minutes *");

            Emulator.getTexts().register("fun.cmd_tptome.keys", "tptome;tp");
            Emulator.getTexts().register("commands.description.cmd_tptome", ":tptome <username>");
            Emulator.getTexts().register("fun.error.not_found", "Could not find %user%");
            Emulator.getTexts().register("fun.error.tp_self", "You cannot teleport yourself in front of you");
            Emulator.getTexts().register("commands.success.cmd_tptome.tptome", "* Teleports %user% to %gender_name% *");

            Emulator.getTexts().register("fun.cmd_superpush.keys", "spush;superpush");
            Emulator.getTexts().register("fun.cmd_superpull.keys", "spull;superpull");

            Emulator.getTexts().register("fun.cmd_eventalert.keys", "eha;evento");
            Emulator.getTexts().register("commands.description.cmd_eventalert", ":eha - Alerta de evento");
            Emulator.getTexts().register("commands.text.cmd_eventalert.titulo", "Um evento está acontecendo!");
            Emulator.getTexts().register("commands.text.cmd_eventalert.subtitulo", "Para desligar o alert digite :eventosoff");
            Emulator.getTexts().register("commands.text.cmd_eventalert.habboair", "Um novo evento está rolando, porém seu dispositivo não é compatível com o alerta de evento.");
            Emulator.getTexts().register("commands.text.cmd_eventalert.roomclose", "O quarto será fechado em 10 segundos.");
            Emulator.getTexts().register("commands.text.cmd_eventalert.disabledtext", "Um novo evento está rolando, use o comando :eventosoff para receber os alertas.");

            Emulator.getTexts().register("fun.cmd_premiar.keys", "premiar");
            Emulator.getTexts().register("commands.description.cmd_premiar", ":premiar - Premia um usuário de evento");
            Emulator.getTexts().register("commands.text.cmd_premiar.lenghterror", "Você deve usar :premiar [usuario]");
            Emulator.getTexts().register("commands.text.cmd_premiar.autopremio", "Você não pode premiar a si mesmo!");
            Emulator.getTexts().register("commands.text.cmd_premiar.userinvalido", "Usuário inválido!");
            Emulator.getTexts().register("commands.text.cmd_premiar.bubble", "%username% ganhou um evento!");

            Emulator.getTexts().register("fun.cmd_roomvideo.keys", "roomvideo");
            Emulator.getTexts().register("commands.description.cmd_roomvideo", ":roomvideo Abre um popup de vídeo na sala");
            Emulator.getTexts().register("commands.description.cmd_roomvideo.error", "Você não digitou um link válido (Youtube, Twitch, Facebook, Xvideos ou PornHUB)");
            Emulator.getTexts().register("commands.description.cmd_roomvideo.errordono", "Você não pode usar esse comando aqui.");

            Emulator.getTexts().register("fun.cmd_sexo.keys", "sexo;transar");
            Emulator.getTexts().register("commands.description.cmd_sexo", ":sexo <user> Faz sexo com um usuário");

            Emulator.getTexts().register("fun.cmd_beijar.keys", "beijar");
            Emulator.getTexts().register("commands.description.cmd_beijar", ":beijar <user> Beija um usuário");
            Emulator.getTexts().register("commands.texts.cmd_beijar.error", "O usuário que você quer beijar está longe demais.");
            Emulator.getTexts().register("commands.texts.cmd_beijar.1", "*Beijando %username%*");

            Emulator.getTexts().register("fun.cmd_abrirquarto.keys", "aq;abrirquarto");
            Emulator.getTexts().register("commands.description.cmd_abrirquarto", ":aq Abre o quarto atual");
            Emulator.getTexts().register("commands.text.cmd_abrirquarto.ok", "O quarto foi aberto!");

            Emulator.getTexts().register("fun.cmd_fecharquarto.keys", "fq;fecharquarto");
            Emulator.getTexts().register("commands.description.cmd_fecharquarto", ":aq Fecha o quarto atual");
            Emulator.getTexts().register("commands.text.cmd_fecharquarto.ok", "O quarto foi fechado!");

            Emulator.getTexts().register("fun.cmd_prefixo.keys", "prefixo");
            Emulator.getTexts().register("commands.description.cmd_prefixo", ":prefixo [palavra]");
            Emulator.getTexts().register("commands.text.cmd_prefixo.lengtherror", "Você deve digitar :prefixo prefixo, para desativar use :prefixo off");
            Emulator.getTexts().register("commands.text.cmd_prefixo.maxlengtherror", "O prefixo deve ter no máximo 11 caracteres.");
            Emulator.getTexts().register("commands.text.cmd_prefixo.adminprefix", "Seu prefixo não pode ser administrativo.");
            Emulator.getTexts().register("commands.text.cmd_prefixo.ok", "Prefixo alterado!");

            Emulator.getTexts().register("fun.cmd_prefixocor.keys", "prefixocor");
            Emulator.getTexts().register("commands.description.cmd_prefixocor", ":prefixocor [cor]");

            Emulator.getTexts().register("fun.cmd_nomecor.keys", "nomecor");
            Emulator.getTexts().register("commands.description.cmd_nomecor", ":nomecor [cor]");

            Emulator.getTexts().register("fun.cmd_loteriacomprar.keys", "loteriacomprar");
            Emulator.getTexts().register("commands.description.cmd_loteriacomprar", ":loteriacomprar Compra um bilhete da loteria");
            Emulator.getTexts().register("commands.text.cmd_loteriacomprar.errorcredits", "Você não tem diamantes necessários para comprar um bilhete, a loteria custa %valor% diamantes!");
            Emulator.getTexts().register("commands.text.cmd_loteriacomprar.buyed", "Bilhete comprado, boa sorte!");
            Emulator.getTexts().register("commands.text.cmd_loteriacomprar.error", "Você já comprou um bilhete da loteria!");

            Emulator.getTexts().register("fun.cmd_loteria.keys", "loteria");
            Emulator.getTexts().register("commands.description.cmd_loteria", ":loteria lista/premiar/contar");
            Emulator.getTexts().register("commands.text.cmd_loteria.error", "Use :loteria contar, lista ou premiar");
            Emulator.getTexts().register("commands.text.cmd_loteria.total", "Há um total de %total% bilhetes vendidos.");
            Emulator.getTexts().register("commands.text.cmd_loteria.error_search_user", "O usuário que ganhou não foi encontrado, talvez ele esteja offline... (Id do usuário: %ïd%)");
            Emulator.getTexts().register("commands.text.cmd_loteria.bubble", "%username% ganhou na loteria.");
            Emulator.getTexts().register("commands.text.cmd_loteria.list", "Listagem de usuários participantes da loteria:<br>");

            Emulator.getTexts().register("fun.cmd_hotelvideo.keys", "hotelvideo");
            Emulator.getTexts().register("commands.description.cmd_hotelvideo", ":hotelvideo link");

            Emulator.getTexts().register("fun.cmd_eventosoff.keys", "eventosoff");
            Emulator.getTexts().register("commands.description.cmd_eventosoff", ":eventosoff");
            Emulator.getTexts().register("commands.text.cmd_eventosoff_disabled", "Agora você não receberá mais alertas de evento!");
            Emulator.getTexts().register("commands.text.cmd_eventosoff_enabled", "Agora você voltará a receber alertas de evento!");

            Emulator.getTexts().register("fun.cmd_cataltd.keys", "cataltd");
            Emulator.getTexts().register("commands.description.cmd_eventosoff", ":cataltd");
            Emulator.getTexts().register("commands.description.cmd_cataltd.notification", "Um novo raro foi adicionado ao hotel, corra para ser o primeiro a comprar!");
            Emulator.getTexts().register("commands.description.cmd_cataltd.bubble", "%username% adicionou um raro ao hotel!");

            Emulator.getTexts().register("fun.cmd_givecredits.keys", "givecredits");
            Emulator.getTexts().register("commands.description.cmd_givecredits", ":givecredits user amount");
            Emulator.getTexts().register("commands.text.cmd_givecredits", "Você enviou %amount% créditos para o usuário %username%!");

            Emulator.getTexts().register("fun.cmd_givepoints.keys", "givepoints");
            Emulator.getTexts().register("commands.description.cmd_givepoints", ":givepoints user point amount");
            Emulator.getTexts().register("commands.text.cmd_givepoints", "Você enviou %amount% %pointname% para o usuário %username%!");

            Emulator.getTexts().register("commands.keys.cmd_roompublic", "roompublic");
            Emulator.getTexts().register("commands.description.cmd_roompublic", ":roompublic <roomid>");
            Emulator.getTexts().register("commands.error.cmd_roompublic.positive", "Room ID must be a positive number above 0");
            Emulator.getTexts().register("commands.error.cmd_roompublic.no_roomid", "No Room ID provided");
            Emulator.getTexts().register("commands.error.cmd_roompublic.room_not_found", "Room ID: %id% not found!");
            Emulator.getTexts().register("commands.success.cmd_roompublic.set", "Room ID: %id% has been set to public status: %status%");

            Emulator.getTexts().register("commands.keys.cmd_emptyphb", "empty");
            Emulator.getTexts().register("commands.description.cmd_emptyphb", ":empty");

            Emulator.getTexts().register("commands.description.cmd_furnidata", ":furnidata");
            Emulator.getTexts().register("furnidata.cmd_furnidata.keys", "furnidata");
            Emulator.getTexts().register("furnidata.cmd_furnidata.on", "Successfully turned furnidata on!");
            Emulator.getTexts().register("furnidata.cmd_furnidata.off", "Successfully turned furnidata off!");

            Emulator.getTexts().register("commands.keys.cmd_amarrar", "amarrar");
            Emulator.getTexts().register("commands.description.cmd_amarrar", ":amarrar user");
            Emulator.getTexts().register("commands.texts.cmd_amarrar.error", "O usuário que você quer amarrar está longe demais.");
            Emulator.getTexts().register("commands.texts.cmd_amarrar.amarrando", "*Amarrando %username%*");
            Emulator.getTexts().register("commands.texts.cmd_amarrar.desamarrando", "*Amarrando %username%*");

            Emulator.getTexts().register("commands.keys.cmd_bater", "bater");
            Emulator.getTexts().register("commands.description.cmd_bater", ":bater user");
            Emulator.getTexts().register("commands.texts.cmd_bater.error", "O usuário que você quer bater está longe demais.");
            Emulator.getTexts().register("commands.texts.cmd_bater.1", "*Leva um soco de %username%*");
            Emulator.getTexts().register("commands.texts.cmd_bater.2", "*Toma esse socão na cara arrombado %username%, seu arrombado*");

            Emulator.getTexts().register("commands.keys.cmd_ondeta", "ondeta");
            Emulator.getTexts().register("commands.description.cmd_ondeta", ":ondeta");
            Emulator.getTexts().register("commands.texts.cmd_ondeta.disabled", "O comando foi desativado!");
            Emulator.getTexts().register("commands.texts.cmd_ondeta.1", "Dê dois cliques no mobi que deseja saber onde está no catálogo, para desativar essa função basta usar o comando novamente.");
            Emulator.getTexts().register("commands.texts.cmd_ondeta.2", "Você pode encontrar esse mobi na loja, visite a página \"%pagename%\".");

            Emulator.getTexts().register("commands.texts.acc_removermobis.error", "Você não pode remover esse mobi pois ele não é seu.");

            Emulator.getTexts().register("interactions.arca.text.distancia", "Você deve chegar mais perto para abrir essa arca.");
            Emulator.getTexts().register("interactions.arca.text.premio.nd", "Prêmio não definido para item %itemid%");
            Emulator.getTexts().register("interactions.arca.text.give_credits", "Você ganhou %valor% moedas!");
            Emulator.getTexts().register("interactions.arca.text.give_duckets", "Você ganhou %valor% duckets!");
            Emulator.getTexts().register("interactions.arca.text.give_item", "Você ganhou o item %valor%!");
            Emulator.getTexts().register("interactions.arca.text.give_diamantes", "Você ganhou %valor% diamantes!");
            Emulator.getTexts().register("interactions.arca.text.give_points", "Você ganhou %valor% %seasonal%!");

            Emulator.getTexts().register("commands.keys.cmd_disablesex", "disablesex");
            Emulator.getTexts().register("commands.description.cmd_disablesex", ":disablesex");
            Emulator.getTexts().register("commands.text.cmd_disablesex_disabled", "Agora você não poderá mais transar!");
            Emulator.getTexts().register("commands.text.cmd_disablesex_enabled", "Agora você voltará a poder transar!");

            Emulator.getTexts().register("phbplugin.text.wheel.cooldown", "Você deve esperar %segundos% para usar esse item.");

            Emulator.getTexts().register("phbplugin.text.mencao.nows", "O usuário %username% te mencionou: %mensagem%");
            Emulator.getTexts().register("phbplugin.text.mencao.auto", "Você não pode se mencionar, tá carente, é?");
            Emulator.getTexts().register("phbplugin.text.mencao.useroff", "O usuário que você tentou mencionar não está online ou não existe.");
            Emulator.getTexts().register("phbplugin.text.mencao.responder.ok", "A próxima mensagem enviada será destinada ao usuário %username%.");
            Emulator.getTexts().register("phbplugin.text.mencao.responder.error", "O usuário %username% não está online!");
            Emulator.getTexts().register("phbplugin.text.mencao.responder", "Sua mensagem foi enviada para o %username%.");

            Emulator.getTexts().register("phbplugin.text.command.cooldown", "Você precisa esperar %segundos% para usar esse comando novamente.");

            Emulator.getTexts().register("phbplugin.profile.respects", "<b>Respeitos:</b>");

            Emulator.getTexts().register("phbplugin.generic.userinvalid", "Usuário inválido!");

            Emulator.getTexts().register("commands.keys.cmd_roomimage", "roomimage");
            Emulator.getTexts().register("commands.description.cmd_roomimage", ":roomimage Abre um popup de imagem na sala");
            Emulator.getTexts().register("commands.description.cmd_roomimage.error", "Você não digitou um link de imagem válido");
            Emulator.getTexts().register("commands.description.cmd_roomimage.errordono", "Você não pode usar esse comando aqui.");

            Emulator.getTexts().register("commands.keys.cmd_hotelimage", "hotelimage");
            Emulator.getTexts().register("commands.description.cmd_hotelimage", ":hotelimage Abre um popup de imagem no hotel inteiro");

            Emulator.getTexts().register("wired.effect.sendusertoroom.roomerror", "O quarto informado no wired não existe!");

            Emulator.getTexts().register("wired.effect.userfreeze.congelado", "Você foi congelado por um Wired!");
            Emulator.getTexts().register("wired.effect.userfreeze.descongelado", "Você foi descongelado por um Wired!");
            Emulator.getTexts().register("wired.effect.closedices.text", "Você fechou %count% dices.");

            Emulator.getTexts().register("commands.keys.cmd_coloradd", "coloradd");
            Emulator.getTexts().register("commands.description.cmd_coloradd", ":coloradd comando de assistência para daltônicos.");

            Emulator.getTexts().register("commands.keys.cmd_cortexto", "cortexto");
            Emulator.getTexts().register("commands.description.cmd_cortexto", ":cortexto muda a cor da sua fala.");

            Emulator.getTexts().register("phbplugin.wireds.givebadge.error", "Um wired tentou te dar um emblema, porém você já possui.");
            Emulator.getTexts().register("phbplugin.wireds.givebadge.success", "Um wired te deu um emblema!");

            Emulator.getTexts().register("phbplugin.wireds.givefurni.error", "O item %itemid% não existe!");
            Emulator.getTexts().register("phbplugin.wireds.givefurni.success", "Um wired te deu um mobi!");

            Emulator.getTexts().register("phbplugin.wireds.givecredits.success", "Um wired te deu %value% créditos!");
            Emulator.getTexts().register("phbplugin.wireds.giveduckets.success", "Um wired te deu %value% duckets!");
            Emulator.getTexts().register("phbplugin.wireds.givediamonds.success", "Um wired te deu %value% diamantes!");
            Emulator.getTexts().register("phbplugin.wireds.givepoints.success", "Um wired te deu %value% pontos!");

            Emulator.getTexts().register("commands.keys.cmd_bemvindo", "bemvindo");
            Emulator.getTexts().register("commands.description.cmd_bemvindo", ":bemvindo user");
            Emulator.getTexts().register("commands.text.cmd_bemvindo", "@%username% seja bem-vindo ao hotel!");


        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
