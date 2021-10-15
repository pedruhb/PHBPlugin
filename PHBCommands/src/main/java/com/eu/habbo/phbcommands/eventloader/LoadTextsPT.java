package com.eu.habbo.phbcommands.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbcommands.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadTextsPT {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadTexts() {
        try {
            LOGGER.info("[PHBCommands] - Loading Texts...");

            Emulator.getTexts().register("commands.cmd_afk.keys", "aus;afk");
            Emulator.getTexts().register("commands.description.cmd_afk", ":afk - Obtenha um efeito de ausente");

            Emulator.getTexts().register("commands.cmd_tptome.keys", "tptome;tp");
            Emulator.getTexts().register("commands.description.cmd_tptome", ":tptome <username>");
            Emulator.getTexts().register("commands.error.not_found", "Não foi possível encontrar o usuário %user%");
            Emulator.getTexts().register("commands.error.tp_self", "Você não pode teletransportar você mesmo.");
            Emulator.getTexts().register("commands.success.cmd_tptome.tptome", "* Teleportou %user% para %gender_name% *");

            Emulator.getTexts().register("commands.cmd_superpush.keys", "spush;superpush");
            Emulator.getTexts().register("commands.cmd_superpull.keys", "spull;superpull");

            Emulator.getTexts().register("commands.cmd_reward.keys", "premiar;reward;payevent");
            Emulator.getTexts().register("commands.description.cmd_reward", ":premiar - Premia um usuário.");
            Emulator.getTexts().register("commands.text.cmd_reward.params", "Você deve usar :premiar [user]");
            Emulator.getTexts().register("commands.text.cmd_reward.self", "Você não pode premiar você mesmo!");
            Emulator.getTexts().register("commands.text.cmd_reward.invalid", "Usuário inválido!");
            Emulator.getTexts().register("commands.text.cmd_reward.success", "%username% ganhou um evento!");

            Emulator.getTexts().register("commands.cmd_rankalert.keys", "rankalert");
            Emulator.getTexts().register("commands.description.cmd_rankalert", ":rankalert [rankid] - alerta usuários com um rank específico");
            Emulator.getTexts().register("commands.text.cmd_rankalert.success", "O alerta foi entregue para %count% usuários.");
            Emulator.getTexts().register("commands.text.cmd_rankalert.error", "Erro ao enviar alerta, cheque os parâmetros.");

            Emulator.getTexts().register("commands.cmd_rewardpromo.keys", "premiarpromo;rewardpromo;paypromo");
            Emulator.getTexts().register("commands.description.cmd_rewardpromo", ":premiarpromo - Premia promoção à um usuário");
            Emulator.getTexts().register("commands.text.cmd_rewardpromo.params", "Você deve usar :premiarpromo [user]");
            Emulator.getTexts().register("commands.text.cmd_rewardpromo.self", "Você não pode premiar você mesmo!");
            Emulator.getTexts().register("commands.text.cmd_rewardpromo.invalid", "Usuário inválido");
            Emulator.getTexts().register("commands.text.cmd_rewardpromo.success", "%username% ganhou uma promoção!");

            Emulator.getTexts().register("commands.cmd_openroom.keys", "aq;abrirquarto;or;openroom");
            Emulator.getTexts().register("commands.description.cmd_openroom", ":abrirquarto - Abre o quarto atual");
            Emulator.getTexts().register("commands.text.cmd_openroom.ok", "O quarto foi aberto!");

            Emulator.getTexts().register("commands.cmd_closeroom.keys", "fq;fecharquarto;cr;closeroom");
            Emulator.getTexts().register("commands.description.cmd_closeroom", ":fecharquarto - Fecha o quarto atual");
            Emulator.getTexts().register("commands.text.cmd_closeroom.ok", "O quarto foi fechado!");

            Emulator.getTexts().register("commands.cmd_cataltd.keys", "cataltd");
            Emulator.getTexts().register("commands.description.cmd_eventosoff", ":cataltd");
            Emulator.getTexts().register("commands.text.cmd_cataltd.notification", "Um novo raro foi adicionado ao catálogo! corra para ser o primeiro a comprar.");
            Emulator.getTexts().register("commands.text.cmd_cataltd.bubble", "%username% adicionou um raro ao hotel!");

            Emulator.getTexts().register("commands.cmd_givecredits.keys", "givecredits");
            Emulator.getTexts().register("commands.description.cmd_givecredits", ":givecredits user quantidade");
            Emulator.getTexts().register("commands.text.cmd_givecredits", "Você enviou %amount% créditos para o usuário %username%!");

            Emulator.getTexts().register("commands.cmd_givepoints.keys", "givepoints");
            Emulator.getTexts().register("commands.description.cmd_givepoints", ":givepoints user point quantidade");
            Emulator.getTexts().register("commands.text.cmd_givepoints.success", "Você enviou %amount% %pointname% para %username%!");

            Emulator.getTexts().register("commands.cmd_roompublic.keys", "roompublic");
            Emulator.getTexts().register("commands.description.cmd_roompublic", ":roompublic - Ativa ou desativa como quarto público");
            Emulator.getTexts().register("commands.error.cmd_roompublic.positive", "O id do quarto deve ser numérico.");
            Emulator.getTexts().register("commands.error.cmd_roompublic.no_roomid", "Nenhum ID especificado");
            Emulator.getTexts().register("commands.error.cmd_roompublic.room_not_found", "Room ID: %id% não encontrada!");
            Emulator.getTexts().register("commands.success.cmd_roompublic.set", "Room ID: %id% has been set to public status: %status%");

            Emulator.getTexts().register("commands.cmd_emptyphb.keys", "empty;emptyphb");
            Emulator.getTexts().register("commands.description.cmd_emptyphb", ":empty - Apaga seus mobis do inventário");
            Emulator.getTexts().register("commands.description.cmd_furnidata", ":furnidata");

            Emulator.getTexts().register("commands.cmd_tie.keys", "amarrar;tie;totie");
            Emulator.getTexts().register("commands.description.cmd_tie", ":amarrar user");
            Emulator.getTexts().register("commands.text.cmd_tie.error", "O usuário está muito longe para ser amarrado.");
            Emulator.getTexts().register("commands.text.cmd_tie.tying", "*Amarrando %username%*");
            Emulator.getTexts().register("commands.text.cmd_tie.untying", "*Desamarrando %username%*");

            Emulator.getTexts().register("commands.cmd_online.keys", "userscount;online;onlines");
            Emulator.getTexts().register("commands.description.cmd_online", ":online - Exibe a quantidade de onlines");
            Emulator.getTexts().register("commands.text.cmd_online", "Temos no momento %users% onlines.");

            Emulator.getTexts().register("commands.keys.cmd_hit", "bater;hit");
            Emulator.getTexts().register("commands.description.cmd_hit", ":bater user");
            Emulator.getTexts().register("commands.text.cmd_hit.error", "O usuário está longe demais.");
            Emulator.getTexts().register("commands.text.cmd_hit.1", "*batendo com força no %username%*");
            Emulator.getTexts().register("commands.text.cmd_hit.2", "*levou uma porrada de  %username%*");

            Emulator.getTexts().register("commands.cmd_whereisit.keys", "whereisit;whereitis;ondeta");
            Emulator.getTexts().register("commands.description.cmd_whereisit", ":ondeta + duplo click no mobi");
            Emulator.getTexts().register("commands.text.cmd_whereisit.disabled", "O comando foi desativado.");
            Emulator.getTexts().register("commands.text.cmd_whereisit.how", "Dê um duplo clique em uma mobília para saber onde está, para desativar, use novamente o comando.");
            Emulator.getTexts().register("commands.text.cmd_whereisit.message", "Esse mobi está na página \"%pagename%\".");
            Emulator.getTexts().register("commands.text.cmd_whereisit.unknow", "Mobília inválida!");

            Emulator.getTexts().register("phbplugin.generic.userinvalid", "Usuário inválido!");

            Emulator.getTexts().register("commands.keys.cmd_textcolor", "cortexto;textocor;saycolor;textcolor;speechcolor");
            Emulator.getTexts().register("commands.description.cmd_textcolor", ":textocor - Muda a cor da sua fala.");
            Emulator.getTexts().register("commands.text.cmd_textcolor.erro", "Você deve usar :textocor [cor]");
            Emulator.getTexts().register("commands.text.cmd_textcolor.example", "Escolha uma cor: preto, verde, vermelho, azul, ciano ou roxo.");
            Emulator.getTexts().register("commands.text.cmd_textcolor.ok", "Cor alterada!");

            Emulator.getTexts().register("commands.cmd_giveachievement.keys", "giveachievement");
            Emulator.getTexts().register("commands.description.cmd_giveachievement", ":giveachievement - Dê pontos de conquista a um usuário");
            Emulator.getTexts().register("commands.text.cmd_giveachievement.invalid_amount", "Valor inválido.");
            Emulator.getTexts().register("commands.text.cmd_giveachievement.received", "Você recebeu %amount% pontos de conquista.");
            Emulator.getTexts().register("commands.text.cmd_giveachievement.sent", "Você enviou %amount% pontos de conquista para %username%.");

            /// Rosie
            Emulator.getTexts().register("commands.description.cmd_buyroom", ":comprarquarto");
            Emulator.getTexts().register("commands.description.cmd_sellroom", ":venderquarto <diamantes>");
            Emulator.getTexts().register("commands.cmd_sellroom.keys", "sellroom;venderquarto");
            Emulator.getTexts().register("commands.rosie.sellroom.removed", "Esse quarto não está disponível para venda!");
            Emulator.getTexts().register("commands.rosie.sellroom.invalid_credits", "%diamonds% diamantes não é um valor válido.");
            Emulator.getTexts().register("commands.rosie.sellroom.has_guild", "Não é possível vender quartos com grupos.");
            Emulator.getTexts().register("commands.rosie.sellroom.confirmed", "Esse quarto está a venda por %currency% diamantes!");
            Emulator.getTexts().register("commands.rosie.sellroom.usage", "Use: :venderquarto <diamantes>");
            Emulator.getTexts().register("commands.rosie.sellroom.forsale", "Esse quarto está sendo vendido pelo %ownername% por %currency% diamantes! Se você quiser comprar, use :comprarquarto sim");
            Emulator.getTexts().register("commands.rosie.sellroom.notforsale", "Esse quarto não está sendo vendido.");
            Emulator.getTexts().register("commands.rosie.sellroom.confirmkey", "sim");
            Emulator.getTexts().register("commands.rosie.buyroom.has_guild", "Você não pode comprar quartos com grupo.");
            Emulator.getTexts().register("commands.rosie.sellroom.bubble.thisroom", "Esse quarto está à venda por %currency% diamantes!");
            Emulator.getTexts().register("commands.rosie.buyroom.bubble.message", "O quarto foi comprado por %newowner%!");
            Emulator.getTexts().register("commands.rosie.buyroom.bubble.message.bought", "%roomname% foi comprado por %newowner%");
            Emulator.getTexts().register("commands.rosie.buyroom.invalid_amount", "Você não tem diamantes o suficiente para comprar esse quarto!");
            Emulator.getTexts().register("commands.rosie.sellroom.owneroffline", "O dono do quarto precisa está online para que você consiga comprar esse quarto!");
            Emulator.getTexts().register("commands.rosie.sellroom.selfbuy", "Você não pode comprar seu próprio quarto!");
            Emulator.getTexts().register("commands.rosie.sellroom.buyroom.usage", "Para comprar esse quarto, use :%key% %confirmkey%");
            Emulator.getTexts().register("commands.cmd_buyroom.keys", "buyroom;comprarquarto");
            Emulator.getTexts().register("commands.rosie.roomforsale.alert", "Esse quarto está a venda, use :comprarquarto para mais informações!");
            Emulator.getTexts().register("commands.rosie.tradebanned", "Você não pode vender um quarto enquanto está com as trocas bloqueadas.");
            Emulator.getTexts().register("commands.rosie.owner.tradebanned", "Você não pode comprar um quarto enquanto está com as trocas bloqueadas.");
            ///

            Emulator.getTexts().register("commands.cmd_viewfakes.keys", "fakes;viewfakes");
            Emulator.getTexts().register("commands.description.cmd_viewfakes", ":fakes - Listagem de usuários com o mesmo IP");
            Emulator.getTexts().register("commands.text.cmd_viewfakes", "Listagem de usuários com o mesmo IP Online:");

            Emulator.getTexts().register("commands.cmd_dj.keys", "dj");
            Emulator.getTexts().register("commands.description.cmd_dj", ":dj - Exibe alerta de DJ Online");
            Emulator.getTexts().register("commands.text.cmd_dj.bubble", "%msg% está ao vivo na rádio!");

            Emulator.getTexts().register("commands.cmd_layphb.keys", "lay;deitar");
            Emulator.getTexts().register("commands.description.cmd_layphb", ":lay - Deita");
            Emulator.getTexts().register("commands.texts.cmd_layphb.error", "Não foi possível deitar, verifique se há espaço disponível, se você está na diagonal ou próximo à porta!");

            Emulator.getTexts().register("commands.cmd_tproom.keys", "warproom;tproom");
            Emulator.getTexts().register("commands.description.cmd_tproom", ":tproom - Teleporta todos do quarto para sua frente");
            Emulator.getTexts().register("commands.text.cmd_tproom.success", "*Eu teletransportei todos do quarto para minha frente*");

            Emulator.getTexts().register("commands.cmd_roomowner.keys", "mudardono;changeowner;roomowner");
            Emulator.getTexts().register("commands.description.cmd_roomowner", ":mudardono [novo dono]");
            Emulator.getTexts().register("commands.text.cmd_roomowner.error.user", "Usuário não encontrado");
            Emulator.getTexts().register("commands.text.cmd_roomowner.error.params", "Você deve usar :mudardono nick do novo dono.");
            Emulator.getTexts().register("commands.text.cmd_roomowner.wait", "Espere alguns momentos..");

            // Veto
            Emulator.getTexts().register("commands.description.cmd_rolldice", ":rolldice [amount]");
            Emulator.getTexts().register("commands.cmd_rolldice.keys", "rolldice;rollthebones;rolldices;rolld");
            Emulator.getTexts().register("commands.veto.cmd_rolldice.rolled", "*Rodando %count% dices*");
            Emulator.getTexts().register("commands.description.cmd_closedice", ":fechardices [todas]");
            Emulator.getTexts().register("commands.cmd_closedice.keys", "closedice;cd;sluitdices;fechardices");
            Emulator.getTexts().register("commands.veto.cmd_closedice.keywordall", "todas");
            Emulator.getTexts().register("commands.veto.cmd_closedice.closed", "*Eu fechei %count% dices*");
            Emulator.getTexts().register("commands.cmd_pay.keys", "pay;transfer");
            Emulator.getTexts().register("commands.veto.cmd_pay.incorrect.usage", "Argumentos do Pay inválido!");
            Emulator.getTexts().register("commands.description.cmd_pay", ":pay <usuario> <quantidade> <tipo moeda>");
            Emulator.getTexts().register("generic.habbo.notfound", "Usuário não encontrado");
            Emulator.getTexts().register("commands.veto.cmd_pay.self", "Você não pode pagar para você mesmo!");
            Emulator.getTexts().register("commands.veto.cmd_pay.invalid_amount", "Valor inválido!");
            Emulator.getTexts().register("commands.veto.cmd_pay.not_enough", "Você não pode pagar para %username% pois você não tem %amount% %type%!");
            Emulator.getTexts().register("commands.veto.cmd_pay.invalid_type", "O tipo %type% de moeda não existe.");
            Emulator.getTexts().register("commands.veto.cmd_pay.received", "%username% te transferiu %amount% %type%!");
            Emulator.getTexts().register("commands.veto.cmd_pay.transferred", "Você transferiu %amount% %type% para %username%!");
            Emulator.getTexts().register("commands.veto.tradebanned", "Você não pode usar esse comando com as trocas banidas.");
            //

            Emulator.getTexts().register("commands.cmd_staffson.keys", "staffson;stafflist");
            Emulator.getTexts().register("commands.description.cmd_staffson", ":stafflist - Obtém uma lista com os staffs onlines");
            Emulator.getTexts().register("commands.text.cmd_staffson", "Listagem de staffs online:");

            Emulator.getTexts().register("commands.cmd_userson.keys", "userson");
            Emulator.getTexts().register("commands.description.cmd_userson", ":userson - Obtém uma lista com os usuários onlines");
            Emulator.getTexts().register("commands.text.cmd_userson.onroom", "está no quarto");
            Emulator.getTexts().register("commands.text.cmd_userson.onhotelview", "está no lobby.");
            Emulator.getTexts().register("commands.text.cmd_userson", "Listafem de usuários online:");

            Emulator.getTexts().register("commands.cmd_rankalert.keys", "rankalert;ra");
            Emulator.getTexts().register("commands.description.cmd_rankalert", ":rankalert");
            Emulator.getTexts().register("commands.texts.cmd_rankalert.success", "Você alertou %count% usuários.");
            Emulator.getTexts().register("commands.texts.cmd_rankalert.error", "Parâmetros inválidos.");

            Emulator.getTexts().register("commands.cmd_flaguser.keys", "flaguser");
            Emulator.getTexts().register("commands.description.cmd_flaguser", ":flaguser");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.ok.target", "Agora você pode mudar o seu nome!");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.ok.client", "O usuário pode mudar o seu nome!");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.error.isyou", "Você não pode usar esse comando em você mesmo.");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.error.user", "Usuário não encontrado!");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.error.params", "Parâmetros inválidos");

            Emulator.getTexts().register("commands.cmd_builder.keys", "builder");
            Emulator.getTexts().register("commands.description.cmd_builder", ":builder");
            Emulator.getTexts().register("commands.text.cmd_builder.room", "Apenas o dono do quarto pode usar esse comando.");

            Emulator.getTexts().register("commands.cmd_invisiblephb.keys", "invisible;invisivel");
            Emulator.getTexts().register("commands.description.cmd_invisiblephb", ":invisivel - Become invisible");
            Emulator.getTexts().register("commands.texts.cmd_invisiblephb.enabled", "You are now invisible, use the command again to disable.");
            Emulator.getTexts().register("commands.texts.cmd_invisiblephb.disabled", "You are now visible.");

            Emulator.getTexts().register("commands.cmd_blockcmd.keys", "blockcmd");
            Emulator.getTexts().register("commands.description.cmd_blockcmd", ":blockcmd");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.error", "Você deve usar :blockcmd list ou :blockcmd <block/unblock> <comando>");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.blocked", "O comando %command% foi bloqueado!");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.unlocked", "O comando %command% foi desbloqueado!");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.list", "Lista de comandos bloqueados no quarto:");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.command.error", "Esse comando está bloqueado nesse quarto!");

            Emulator.getTexts().register("commands.cmd_update_catalog_phb.keys", "update_catalog");
            Emulator.getTexts().register("commands.description.cmd_update_catalog_phb", ":update_catalog");
            Emulator.getTexts().register("commands.text.cmd_update_catalog_phb.ok", "O catálogo foi atualizado :)");

            /// Nome de cores cornome e prefixo
            Emulator.getTexts().register("phbplugin.generic.black", "preto");
            Emulator.getTexts().register("phbplugin.generic.green", "verde");
            Emulator.getTexts().register("phbplugin.generic.red", "vermelho");
            Emulator.getTexts().register("phbplugin.generic.yellow", "amarelo");
            Emulator.getTexts().register("phbplugin.generic.blue", "azul");
            Emulator.getTexts().register("phbplugin.generic.cyan", "ciano");
            Emulator.getTexts().register("phbplugin.generic.brown", "marrom");
            Emulator.getTexts().register("phbplugin.generic.purple", "roxo");
            Emulator.getTexts().register("phbplugin.generic.rainbow", "arcoiris");
            Emulator.getTexts().register("phbplugin.generic.random", "random");

            Emulator.getTexts().register("commands.cmd_loginstaff.keys", "loginstaff;pin;stafflogin;staffpin;staff");
            Emulator.getTexts().register("commands.description.cmd_loginstaff", ":loginstaff [pin]");
            Emulator.getTexts().register("commands.text.cmd_loginstaff.error", "Você só pode usar comandos após o loginstaff!");
            Emulator.getTexts().register("commands.text.cmd_loginstaff.bubble", "%username% fez o login staff!");
            Emulator.getTexts().register("commands.text.cmd_loginstaff.bubbleError", "%username% errou a senha do login staff!");
            Emulator.getTexts().register("commands.text.cmd_loginstaff.commandError", "Tente :loginstaff [pin].");

            Emulator.getTexts().register("commands.cmd_goto.keys", "goto;ir");
            Emulator.getTexts().register("commands.description.cmd_goto", ":goto [roomid]");
            Emulator.getTexts().register("commands.texts.cmd_goto.invalid", "Quarto inválido!");

            Emulator.getTexts().register("commands.cmd_randomuser.keys", "randomuser;sortearuser");
            Emulator.getTexts().register("commands.description.cmd_randomuser", ":randomuser - Escolhe um usuário aleatório");
            Emulator.getTexts().register("commands.text.cmd_randomuser.bubble", "%gameclient% sorteou o usuário %username%!");
            Emulator.getTexts().register("commands.text.cmd_randomuser.whisper", "Você sorteou o usuário %username%!");

            Emulator.getTexts().register("commands.cmd_roomrandomuser.keys", "roomrandomuser;sortearuserquarto");
            Emulator.getTexts().register("commands.description.cmd_roomrandomuser", ":roomrandomuser - Escolhe um usuário aleatório do quarto");
            Emulator.getTexts().register("commands.text.cmd_roomrandomuser.bubble", "%gameclient% sorteou o usuário %username%!");
            Emulator.getTexts().register("commands.text.cmd_roomrandomuser.whisper", "Você sorteou o usuário %username%!");

            Emulator.getTexts().register("commands.cmd_sit.keys", "sit;sentar");
            Emulator.getTexts().register("commands.cmd_hit.keys", "hit;bater");

            Emulator.getTexts().register("commands.description.cmd_hidewired", ":hidewired - Esconde os wireds do quarto");
            Emulator.getTexts().register("commands.description.cmd_superpush", ":superpush - Empurra o usuário");
            Emulator.getTexts().register("commands.cmd_hit.keys", "hit;bater");

        } catch (Exception ex) {
           LOGGER.error(ex.getMessage());
        }
    }
}
