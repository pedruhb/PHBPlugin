package com.eu.habbo.phbplugin.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbplugin.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadTexts {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadTexts() {
        try {
            LOGGER.info("[PHBCommands] - Loading Texts...");

            Emulator.getTexts().register("fun.cmd_tptome.keys", "tptome;tp");
            Emulator.getTexts().register("commands.description.cmd_tptome", ":tptome <username>");
            Emulator.getTexts().register("fun.error.not_found", "Could not find %user%");
            Emulator.getTexts().register("fun.error.tp_self", "You cannot teleport yourself in front of you");
            Emulator.getTexts().register("commands.success.cmd_tptome.tptome", "* Teleports %user% to %gender_name% *");

            Emulator.getTexts().register("fun.cmd_superpush.keys", "spush;superpush");
            Emulator.getTexts().register("fun.cmd_superpull.keys", "spull;superpull");

            Emulator.getTexts().register("fun.cmd_premiar.keys", "premiar");
            Emulator.getTexts().register("commands.description.cmd_premiar", ":premiar - Premia um usuário de evento");
            Emulator.getTexts().register("commands.text.cmd_premiar.lenghterror", "Você deve usar :premiar [usuario]");
            Emulator.getTexts().register("commands.text.cmd_premiar.autopremio", "Você não pode premiar a si mesmo!");
            Emulator.getTexts().register("commands.text.cmd_premiar.userinvalido", "Usuário inválido!");
            Emulator.getTexts().register("commands.text.cmd_premiar.bubble", "%username% ganhou um evento!");

            Emulator.getTexts().register("fun.cmd_abrirquarto.keys", "aq;abrirquarto");
            Emulator.getTexts().register("commands.description.cmd_abrirquarto", ":aq Abre o quarto atual");
            Emulator.getTexts().register("commands.text.cmd_abrirquarto.ok", "O quarto foi aberto!");

            Emulator.getTexts().register("commands.cmd_closeroom.keys", "fq;fecharquarto;cr;closeroom");
            Emulator.getTexts().register("commands.description.cmd_closeroom", ":closeroom - Close the current room");
            Emulator.getTexts().register("commands.text.cmd_closeroom.ok", "The room was closed!");

            Emulator.getTexts().register("fun.cmd_prefixo.keys", "prefixo");
            Emulator.getTexts().register("commands.description.cmd_prefixo", ":prefixo [palavra]");
            Emulator.getTexts().register("commands.text.cmd_prefixo.lengtherror", "Você deve digitar :prefixo prefixo, para desativar use :prefixo off");
            Emulator.getTexts().register("commands.text.cmd_prefixo.maxlengtherror", "O prefixo deve ter no máximo 11 caracteres.");
            Emulator.getTexts().register("commands.text.cmd_prefixo.adminprefix", "Seu prefixo não pode ser administrativo.");
            Emulator.getTexts().register("commands.text.cmd_prefixo.ok", "Prefixo alterado!");

            Emulator.getTexts().register("fun.cmd_prefixocor.keys", "prefixocor;corprefixo");
            Emulator.getTexts().register("commands.description.cmd_prefixocor", ":prefixocor [cor]");
            Emulator.getTexts().register("phbplugin.cmd_prefixocor.example", "Você deve digitar :prefixocor cor");
            Emulator.getTexts().register("phbplugin.cmd_prefixocor.cores", "Escolha entre as cores: preto, verde, vermelho, amarelo, azul, marrom ou roxo, rainbow ou aleatorio. Você também pode ver mais cores na loja.");
            Emulator.getTexts().register("phbplugin.cmd_prefixocor.sucesso", "Cor alterada!");

            Emulator.getTexts().register("commands.text.cmd_namecolor.success", "Cor alterada!");
            Emulator.getTexts().register("commands.cmd_namecolor.keys", "nomecor;cornome;namecolor");
            Emulator.getTexts().register("commands.description.cmd_namecolor", ":namecolor [color]");
            Emulator.getTexts().register("commands.text.cmd_namecolor.example", "You must type :name color");
            Emulator.getTexts().register("commands.text.cmd_namecolor.color", "Choose from colors: black, green, red, yellow, blue, brown or purple, rainbow or random. You can also see more colors in the store.");

            Emulator.getTexts().register("commands.cmd_cataltd.keys", "cataltd");
            Emulator.getTexts().register("commands.description.cmd_eventosoff", ":cataltd");
            Emulator.getTexts().register("commands.text.cmd_cataltd.notification", "A new rare has been added to the hotel, hurry up to be the first to buy!");
            Emulator.getTexts().register("commands.text.cmd_cataltd.bubble", "%username% added a rare to the hotel!");

            Emulator.getTexts().register("fun.cmd_givecredits.keys", "givecredits");
            Emulator.getTexts().register("commands.description.cmd_givecredits", ":givecredits user amount");
            Emulator.getTexts().register("commands.text.cmd_givecredits", "Você enviou %amount% créditos para o usuário %username%!");

            Emulator.getTexts().register("fun.cmd_givepoints.keys", "givepoints");
            Emulator.getTexts().register("commands.description.cmd_givepoints", ":givepoints user point amount");
            Emulator.getTexts().register("commands.text.cmd_givepoints", "Você enviou %amount% %pointname% para o usuário %username%!");

            Emulator.getTexts().register("commands.keys.cmd_roompublic", "roompublic");
            Emulator.getTexts().register("commands.description.cmd_roompublic", ":roompublic");
            Emulator.getTexts().register("commands.error.cmd_roompublic.positive", "Room ID must be a positive number above 0");
            Emulator.getTexts().register("commands.error.cmd_roompublic.no_roomid", "No Room ID provided");
            Emulator.getTexts().register("commands.error.cmd_roompublic.room_not_found", "Room ID: %id% not found!");
            Emulator.getTexts().register("commands.success.cmd_roompublic.set", "Room ID: %id% has been set to public status: %status%");

            Emulator.getTexts().register("commands.keys.cmd_emptyphb", "empty");
            Emulator.getTexts().register("commands.description.cmd_emptyphb", ":empty");
            Emulator.getTexts().register("commands.description.cmd_furnidata", ":furnidata");

            Emulator.getTexts().register("commands.keys.cmd_tie", "amarrar;tie;totie");
            Emulator.getTexts().register("commands.description.cmd_tie", ":tie user");
            Emulator.getTexts().register("commands.text.cmd_tie.error", "The user you want to tie is too far away.");
            Emulator.getTexts().register("commands.text.cmd_tie.tying", "*Tying up %username%*");
            Emulator.getTexts().register("commands.text.cmd_tie.untying", "*Untying %username%*");

            Emulator.getTexts().register("commands.keys.cmd_hit", "bater;hit");
            Emulator.getTexts().register("commands.description.cmd_hit", ":hit user");
            Emulator.getTexts().register("commands.text.cmd_hit.error", "The user you want to beat is too far away.");
            Emulator.getTexts().register("commands.text.cmd_hit.1", "*takes a punch from %username%*");
            Emulator.getTexts().register("commands.text.cmd_hit.2", "*Take this punch in the face %username%*");

            Emulator.getTexts().register("commands.keys.cmd_ondeta", "ondeta");
            Emulator.getTexts().register("commands.description.cmd_ondeta", ":ondeta");
            Emulator.getTexts().register("commands.texts.cmd_ondeta.disabled", "O comando foi desativado!");
            Emulator.getTexts().register("commands.texts.cmd_ondeta.1", "Dê dois cliques no mobi que deseja saber onde está no catálogo, para desativar essa função basta usar o comando novamente.");
            Emulator.getTexts().register("commands.texts.cmd_ondeta.2", "Você pode encontrar esse mobi na loja, visite a página \"%pagename%\".");

            Emulator.getTexts().register("phbplugin.generic.userinvalid", "Invalid User!");

            Emulator.getTexts().register("commands.keys.cmd_textcolor", "cortexto;textocor;saycolor;textcolor;speechcolor");
            Emulator.getTexts().register("commands.description.cmd_textcolor", ":textcolor - changes the color of your speech.");
            Emulator.getTexts().register("commands.text.cmd_textcolor.erro", "You must type :text [color]");
            Emulator.getTexts().register("commands.text.cmd_textcolor.example", "Choose from colors: black, green, red, blue, cyan or purple.");
            Emulator.getTexts().register("commands.text.cmd_textcolor.ok", "Color changed!");

            /// Rosie
            Emulator.getTexts().register("commands.description.cmd_buyroom", ":buyroom");
            Emulator.getTexts().register("commands.description.cmd_sellroom", ":sellroom <diamonds>");
            Emulator.getTexts().register("commands.rosie.sellroom.keys", "sellroom;venderquarto");
            Emulator.getTexts().register("commands.rosie.sellroom.removed", "This room has been withdrawn from sale.");
            Emulator.getTexts().register("commands.rosie.sellroom.invalid_credits", "%diamonds% diamonds is an invalid value!");
            Emulator.getTexts().register("commands.rosie.sellroom.has_guild", "It is not possible to sell rooms that have a group.");
            Emulator.getTexts().register("commands.rosie.sellroom.confirmed", "This room is for sale for %currency% diamonds!");
            Emulator.getTexts().register("commands.rosie.sellroom.usage", "Use: :sellroom <diamonds>");
            Emulator.getTexts().register("commands.rosie.sellroom.forsale", "This room is being sold by %ownername% for %currency% diamonds! If you want to buy it use :buyroom yes");
            Emulator.getTexts().register("commands.rosie.sellroom.notforsale", "This room is not being sold.");
            Emulator.getTexts().register("commands.rosie.sellroom.confirmkey", "yes");
            Emulator.getTexts().register("commands.rosie.buyroom.has_guild", "You cannot buy this room as it has a group.");
            Emulator.getTexts().register("commands.rosie.sellroom.bubble.thisroom", "This room is for sale for %currency% diamonds!");
            Emulator.getTexts().register("commands.rosie.buyroom.bubble.message", "This room was purchased by %newowner%!");
            Emulator.getTexts().register("commands.rosie.buyroom.bubble.message.bought", "%roomname% was bought by %newowner%");
            Emulator.getTexts().register("commands.rosie.buyroom.invalid_amount", "You don't have enough diamonds to buy this room!");
            Emulator.getTexts().register("commands.rosie.sellroom.owneroffline", "Room owner is offline.");
            Emulator.getTexts().register("commands.rosie.sellroom.selfbuy", "You can't buy your own room.");
            Emulator.getTexts().register("commands.rosie.sellroom.buyroom.usage", "To buy the room use :%key% %confirmkey%");
            Emulator.getTexts().register("commands.rosie.buyroom.keys", "buyroom;comprarquarto");
            Emulator.getTexts().register("commands.rosie.roomforsale.alert", "This room is for sale. Type :buyroom for more information.");
            Emulator.getTexts().register("commands.rosie.tradebanned", "You cannot sell this room as trading is banned!");
            Emulator.getTexts().register("commands.rosie.owner.tradebanned", "You cannot buy this room as its owner is banned from trading!");
            ///

            Emulator.getTexts().register("commands.keys.cmd_viewfakes", "fakes;viewfakes");
            Emulator.getTexts().register("commands.description.cmd_viewfakes", ":fakes");
            Emulator.getTexts().register("commands.text.cmd_viewfakes", "Listagem de contas no mesmo ip de usuários online:");

            Emulator.getTexts().register("commands.keys.cmd_dj", "dj");
            Emulator.getTexts().register("commands.description.cmd_dj", ":dj");
            Emulator.getTexts().register("commands.text.cmd_dj.bubble", "%msg% está ao vivo na rádio!");

            Emulator.getTexts().register("commands.keys.cmd_layphb", "lay;deitar");
            Emulator.getTexts().register("commands.description.cmd_layphb", ":lay");
            Emulator.getTexts().register("commands.texts.cmd_layphb.error", "Não foi possível usar o lay, verifique o piso ao redor e se você está em diagonal.");

            Emulator.getTexts().register("commands.keys.cmd_tproom", "warproom;tproom");
            Emulator.getTexts().register("commands.description.cmd_tproom", ":tproom");
            Emulator.getTexts().register("commands.texts.cmd_tproom.success", "* Teletransportei todos os usuários do quarto para a minha frente *");

            Emulator.getTexts().register("commands.keys.cmd_mudardono", "mudardono");
            Emulator.getTexts().register("commands.description.cmd_mudardono", ":mudardono");
            Emulator.getTexts().register("commands.texts.cmd_mudardono.error.user", "O usuário não foi encontrado.");
            Emulator.getTexts().register("commands.texts.cmd_mudardono.error.params", "Você deve por o nome do novo dono logo após do comando.");
            Emulator.getTexts().register("commands.texts.cmd_mudardono.aguarde", "Aguarde alguns instantes...");

            // Veto
            Emulator.getTexts().register("commands.description.cmd_rolldice", ":rolldice [amount]");
            Emulator.getTexts().register("commands.veto.cmd_rolldice.keys", "rolldice;rollthebones;rolldices;rolld");
            Emulator.getTexts().register("commands.veto.cmd_rolldice.rolled", "*Rolling %count% dices*");
            Emulator.getTexts().register("commands.description.cmd_closedice", ":closedice [all]");
            Emulator.getTexts().register("commands.veto.cmd_closedice.keys", "closedice;cd;sluitdices");
            Emulator.getTexts().register("commands.veto.cmd_closedice.keywordall", "all");
            Emulator.getTexts().register("commands.veto.cmd_closedice.closed", "*I closed %count% dices*");
            Emulator.getTexts().register("commands.veto.cmd_pay.keys", "pay;transfer");
            Emulator.getTexts().register("commands.veto.cmd_pay.incorrect.usage", "Invalid pay arguments.");
            Emulator.getTexts().register("commands.description.cmd_pay", ":pay <username> <amount> <currency>");
            Emulator.getTexts().register("generic.habbo.notfound", "User not found.");
            Emulator.getTexts().register("commands.veto.cmd_pay.self", "You cannot pay yourself!");
            Emulator.getTexts().register("commands.veto.cmd_pay.invalid_amount", "Invalid value!");
            Emulator.getTexts().register("commands.veto.cmd_pay.not_enough", "You cannot pay %username%. You don't have %amount% %type%!");
            Emulator.getTexts().register("commands.veto.cmd_pay.invalid_type", "Credit type %type% does not exist!");
            Emulator.getTexts().register("commands.veto.cmd_pay.received", "%username% has transferred you %amount% %type%!");
            Emulator.getTexts().register("commands.veto.cmd_pay.transferred", "You paid %amount% %type% to %username%!");
            Emulator.getTexts().register("commands.veto.tradebanned", "You cannot use this command as trades are banned.");
            //

            Emulator.getTexts().register("commands.keys.cmd_staffson", "staffson");
            Emulator.getTexts().register("commands.description.cmd_staffson", ":staffson");
            Emulator.getTexts().register("commands.text.cmd_staffson", "Listagem de staffs online:");

            Emulator.getTexts().register("commands.keys.cmd_userson", "userson");
            Emulator.getTexts().register("commands.description.cmd_userson", ":userson");
            Emulator.getTexts().register("commands.texts.cmd_userson.onroom", "está no quarto");
            Emulator.getTexts().register("commands.texts.cmd_userson.onhotelview", "está no lobby.");
            Emulator.getTexts().register("commands.text.cmd_userson", "Listagem de usuários online:");

            Emulator.getTexts().register("commands.keys.cmd_rankalert", "rankalert;ra");
            Emulator.getTexts().register("commands.description.cmd_rankalert", ":rankalert");
            Emulator.getTexts().register("commands.texts.cmd_rankalert.success", "Você alertou %count% usuários.");
            Emulator.getTexts().register("commands.texts.cmd_rankalert.error", "Parâmetros inválidos.");

            Emulator.getTexts().register("commands.keys.cmd_flaguser", "flaguser");
            Emulator.getTexts().register("commands.description.cmd_flaguser", ":flaguser");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.ok.target", "Now you can change your name.");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.ok.client", "Now the user can change their name.");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.error.isyou", "You cannot use this command on yourself.");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.error.user", "User not found.");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.error.params", "Invalid parameters.");

            Emulator.getTexts().register("commands.keys.cmd_builder", "builder");
            Emulator.getTexts().register("commands.description.cmd_builder", ":builder");
            Emulator.getTexts().register("commands.text.cmd_builder.room", "Apenas o dono do quarto pode utilizar esse comando.");

            Emulator.getTexts().register("commands.keys.cmd_invisiblephb", "invisible;invisivel");
            Emulator.getTexts().register("commands.description.cmd_invisiblephb", ":invisivel - Fica invisível");
            Emulator.getTexts().register("commands.texts.cmd_invisiblephb.enabled", "Agora você está invisível, use o comando novamente para desativar.");
            Emulator.getTexts().register("commands.texts.cmd_invisiblephb.disabled", "Agora você está visível..");

            Emulator.getTexts().register("commands.keys.cmd_blockcmd", "blockcmd");
            Emulator.getTexts().register("commands.description.cmd_blockcmd", ":blockcmd");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.error", "You must use :blockcmd list or :blockcmd <block/unblock> <command>");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.blocked", "The command %command% has been blocked.");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.unlocked", "The command %command% has been unblocked.");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.list", "List of blocked commands in this room:");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.command.error", "That command has been blocked in this room.");

            Emulator.getTexts().register("commands.keys.cmd_update_catalog_phb", "update_catalog");
            Emulator.getTexts().register("commands.description.cmd_update_catalog_phb", ":update_catalog");
            Emulator.getTexts().register("commands.text.cmd_update_catalog_phb.ok", "O catálogo foi atualizado :)");

            Emulator.getTexts().register("commands.keys.cmd_nitro", "nitrar");
            Emulator.getTexts().register("commands.description.cmd_nitro", ":nitrar - Desativa/Ativa nitro em eventos.");
            Emulator.getTexts().register("commands.text.cmd_nitro.enabled", "Agora você será enviado para quartos de eventos automaticamente.");
            Emulator.getTexts().register("commands.text.cmd_nitro.disabled", "Agora você não será enviado para quartos de eventos automaticamente.");

            /// Nome de cores cornome e prefixo
            Emulator.getTexts().register("phbplugin.generic.black", "black");
            Emulator.getTexts().register("phbplugin.generic.green", "green");
            Emulator.getTexts().register("phbplugin.generic.red", "red");
            Emulator.getTexts().register("phbplugin.generic.yellow", "yellow");
            Emulator.getTexts().register("phbplugin.generic.blue", "blue");
            Emulator.getTexts().register("phbplugin.generic.cyan", "cyan");
            Emulator.getTexts().register("phbplugin.generic.brown", "brown");
            Emulator.getTexts().register("phbplugin.generic.purple", "purple");
            Emulator.getTexts().register("phbplugin.generic.rainbow", "rainbow");
            Emulator.getTexts().register("phbplugin.generic.random", "random");

            Emulator.getTexts().register("commands.keys.cmd_loginstaff", "loginstaff;pin;stafflogin");
            Emulator.getTexts().register("commands.description.cmd_loginstaff", ":stafflogin");
            Emulator.getTexts().register("commands.texts.cmd_loginstaff.error", "Você só pode usar comandos após realizar o login staff.");
            Emulator.getTexts().register("commands.texts.cmd_loginstaff.bubble", "%username% fez o login staff!");
            Emulator.getTexts().register("commands.texts.cmd_loginstaff.bubbleErro", "%username% errou a senha do login staff!");
            Emulator.getTexts().register("commands.texts.cmd_loginstaff.erroComando", "Use :loginstaff pin.");

            Emulator.getTexts().register("commands.keys.cmd_goto", "goto");
            Emulator.getTexts().register("commands.description.cmd_goto", ":goto");
            Emulator.getTexts().register("commands.texts.cmd_goto.invalido", "Quarto inválido!");


        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
