package com.eu.habbo.phbcommands.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbcommands.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadTexts {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadTexts() {
        try {
            LOGGER.info("[PHBCommands] - Loading Texts...");

            Emulator.getTexts().register("commands.cmd_afk.keys", "aus;afk");
            Emulator.getTexts().register("commands.description.cmd_afk", ":afk - Get AFK enable");

            Emulator.getTexts().register("commands.cmd_tptome.keys", "tptome;tp");
            Emulator.getTexts().register("commands.description.cmd_tptome", ":tptome <username>");
            Emulator.getTexts().register("commands.error.not_found", "Could not find %user%");
            Emulator.getTexts().register("commands.error.tp_self", "You cannot teleport yourself in front of you");
            Emulator.getTexts().register("commands.success.cmd_tptome.tptome", "* Teleports %user% to %gender_name% *");

            Emulator.getTexts().register("commands.cmd_superpush.keys", "spush;superpush");
            Emulator.getTexts().register("commands.cmd_superpull.keys", "spull;superpull");

            Emulator.getTexts().register("commands.cmd_reward.keys", "premiar;reward;payevent");
            Emulator.getTexts().register("commands.description.cmd_reward", ":reward - Award an event user");
            Emulator.getTexts().register("commands.text.cmd_reward.params", "You must use :reward [user]");
            Emulator.getTexts().register("commands.text.cmd_reward.self", "You cannot reward yourself!");
            Emulator.getTexts().register("commands.text.cmd_reward.invalid", "Invalid User!");
            Emulator.getTexts().register("commands.text.cmd_reward.success", "%username% has won an event!");

            Emulator.getTexts().register("commands.cmd_rankalert.keys", "rankalert");
            Emulator.getTexts().register("commands.description.cmd_rankalert", ":rankalert [rankid] - Alert all users with specific rank");
            Emulator.getTexts().register("commands.text.cmd_rankalert.success", "The alert was received by %count% users.");
            Emulator.getTexts().register("commands.text.cmd_rankalert.error", "Error sending alert, check parameters.");

            Emulator.getTexts().register("commands.cmd_rewardpromo.keys", "premiarpromo;rewardpromo;paypromo");
            Emulator.getTexts().register("commands.description.cmd_rewardpromo", ":rewardpromo - Award an promo user");
            Emulator.getTexts().register("commands.text.cmd_rewardpromo.params", "You must use :rewardpromo [user]");
            Emulator.getTexts().register("commands.text.cmd_rewardpromo.self", "You cannot reward yourself!");
            Emulator.getTexts().register("commands.text.cmd_rewardpromo.invalid", "Invalid User!");
            Emulator.getTexts().register("commands.text.cmd_rewardpromo.success", "%username% has won an promotion!");

            Emulator.getTexts().register("commands.cmd_openroom.keys", "aq;abrirquarto;or;openroom");
            Emulator.getTexts().register("commands.description.cmd_openroom", ":openroom - Open current room");
            Emulator.getTexts().register("commands.text.cmd_openroom.ok", "The room was opened!");

            Emulator.getTexts().register("commands.cmd_closeroom.keys", "fq;fecharquarto;cr;closeroom");
            Emulator.getTexts().register("commands.description.cmd_closeroom", ":closeroom - Close the current room");
            Emulator.getTexts().register("commands.text.cmd_closeroom.ok", "The room was closed!");

            Emulator.getTexts().register("commands.text.cmd_namecolor.success", "Cor alterada!");
            Emulator.getTexts().register("commands.cmd_namecolor.keys", "nomecor;cornome;namecolor");
            Emulator.getTexts().register("commands.description.cmd_namecolor", ":namecolor [color]");
            Emulator.getTexts().register("commands.text.cmd_namecolor.example", "You must type :name color");
            Emulator.getTexts().register("commands.text.cmd_namecolor.color", "Choose from colors: black, green, red, yellow, blue, brown or purple, rainbow or random. You can also see more colors in the store.");

            Emulator.getTexts().register("commands.cmd_cataltd.keys", "cataltd");
            Emulator.getTexts().register("commands.description.cmd_eventosoff", ":cataltd");
            Emulator.getTexts().register("commands.text.cmd_cataltd.notification", "A new rare has been added to the hotel, hurry up to be the first to buy!");
            Emulator.getTexts().register("commands.text.cmd_cataltd.bubble", "%username% added a rare to the hotel!");

            Emulator.getTexts().register("commands.cmd_givecredits.keys", "givecredits");
            Emulator.getTexts().register("commands.description.cmd_givecredits", ":givecredits user amount");
            Emulator.getTexts().register("commands.text.cmd_givecredits", "Você enviou %amount% créditos para o usuário %username%!");

            Emulator.getTexts().register("commands.cmd_givepoints.keys", "givepoints");
            Emulator.getTexts().register("commands.description.cmd_givepoints", ":givepoints user point amount");
            Emulator.getTexts().register("commands.text.cmd_givepoints.success", "You have sent %amount% %pointname% to user %username%!");

            Emulator.getTexts().register("commands.cmd_roompublic.keys", "roompublic");
            Emulator.getTexts().register("commands.description.cmd_roompublic", ":roompublic");
            Emulator.getTexts().register("commands.error.cmd_roompublic.positive", "Room ID must be a positive number above 0");
            Emulator.getTexts().register("commands.error.cmd_roompublic.no_roomid", "No Room ID provided");
            Emulator.getTexts().register("commands.error.cmd_roompublic.room_not_found", "Room ID: %id% not found!");
            Emulator.getTexts().register("commands.success.cmd_roompublic.set", "Room ID: %id% has been set to public status: %status%");

            Emulator.getTexts().register("commands.cmd_emptyphb.keys", "empty;emptyphb");
            Emulator.getTexts().register("commands.description.cmd_emptyphb", ":empty");
            Emulator.getTexts().register("commands.description.cmd_furnidata", ":furnidata");

            Emulator.getTexts().register("commands.cmd_tie.keys", "amarrar;tie;totie");
            Emulator.getTexts().register("commands.description.cmd_tie", ":tie user");
            Emulator.getTexts().register("commands.text.cmd_tie.error", "The user you want to tie is too far away.");
            Emulator.getTexts().register("commands.text.cmd_tie.tying", "*Tying up %username%*");
            Emulator.getTexts().register("commands.text.cmd_tie.untying", "*Untying %username%*");

            Emulator.getTexts().register("commands.cmd_online.keys", "userscount;online;onlines");
            Emulator.getTexts().register("commands.description.cmd_online", ":online - Show user online amount");
            Emulator.getTexts().register("commands.text.cmd_online", "We currently have %users% users online.");

            Emulator.getTexts().register("commands.keys.cmd_hit", "bater;hit");
            Emulator.getTexts().register("commands.description.cmd_hit", ":hit user");
            Emulator.getTexts().register("commands.text.cmd_hit.error", "The user you want to beat is too far away.");
            Emulator.getTexts().register("commands.text.cmd_hit.1", "*takes a punch from %username%*");
            Emulator.getTexts().register("commands.text.cmd_hit.2", "*Take this punch in the face %username%*");

            Emulator.getTexts().register("commands.cmd_whereisit.keys", "whereisit;whereitis;ondeta");
            Emulator.getTexts().register("commands.description.cmd_ondeta", ":whereisit + double click in furni ");
            Emulator.getTexts().register("commands.text.cmd_ondeta.disabled", "The command has been disabled!");
            Emulator.getTexts().register("commands.text.cmd_ondeta.how", "Double click on the furni you want to know where it is in the catalog, to disable this function just use the command again.");
            Emulator.getTexts().register("commands.text.cmd_ondeta.message", "You can find this furni in the store, visit the page \"%pagename%\".");

            Emulator.getTexts().register("phbplugin.generic.userinvalid", "Invalid User!");

            Emulator.getTexts().register("commands.keys.cmd_textcolor", "cortexto;textocor;saycolor;textcolor;speechcolor");
            Emulator.getTexts().register("commands.description.cmd_textcolor", ":textcolor - changes the color of your speech.");
            Emulator.getTexts().register("commands.text.cmd_textcolor.erro", "You must type :text [color]");
            Emulator.getTexts().register("commands.text.cmd_textcolor.example", "Choose from colors: black, green, red, blue, cyan or purple.");
            Emulator.getTexts().register("commands.text.cmd_textcolor.ok", "Color changed!");

            Emulator.getTexts().register("commands.cmd_giveachievement.keys", "giveachievement");
            Emulator.getTexts().register("commands.description.cmd_giveachievement", ":giveachievement - Give points to user");
            Emulator.getTexts().register("commands.text.cmd_giveachievement.invalid_amount", "Invalid amount.");
            Emulator.getTexts().register("commands.text.cmd_giveachievement.received", "You received %amount% achievement points");
            Emulator.getTexts().register("commands.text.cmd_giveachievement.sent", "You sent %amount% points to %username%.");

            /// Rosie
            Emulator.getTexts().register("commands.description.cmd_buyroom", ":buyroom");
            Emulator.getTexts().register("commands.description.cmd_sellroom", ":sellroom <diamonds>");
            Emulator.getTexts().register("commands.cmd_sellroom.keys", "sellroom;venderquarto");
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
            Emulator.getTexts().register("commands.cmd_buyroom.keys", "buyroom;comprarquarto");
            Emulator.getTexts().register("commands.rosie.roomforsale.alert", "This room is for sale. Type :buyroom for more information.");
            Emulator.getTexts().register("commands.rosie.tradebanned", "You cannot sell this room as trading is banned!");
            Emulator.getTexts().register("commands.rosie.owner.tradebanned", "You cannot buy this room as its owner is banned from trading!");
            ///

            Emulator.getTexts().register("commands.cmd_viewfakes.keys", "fakes;viewfakes");
            Emulator.getTexts().register("commands.description.cmd_viewfakes", ":fakes");
            Emulator.getTexts().register("commands.text.cmd_viewfakes", "Listing of accounts on the same ip as online users:");

            Emulator.getTexts().register("commands.cmd_dj.keys", "dj");
            Emulator.getTexts().register("commands.description.cmd_dj", ":dj");
            Emulator.getTexts().register("commands.text.cmd_dj.bubble", "%msg% está ao vivo na rádio!");

            Emulator.getTexts().register("commands.cmd_layphb.keys", "lay;deitar");
            Emulator.getTexts().register("commands.description.cmd_layphb", ":lay");
            Emulator.getTexts().register("commands.texts.cmd_layphb.error", "It was not possible to use the lay, check the surrounding floor and that you are diagonally.");

            Emulator.getTexts().register("commands.cmd_tproom.keys", "warproom;tproom");
            Emulator.getTexts().register("commands.description.cmd_tproom", ":tproom");
            Emulator.getTexts().register("commands.text.cmd_tproom.success", "*I teleported all users in the room in front of me*");

            Emulator.getTexts().register("commands.cmd_roomowner.keys", "mudardono;changeowner;roomowner");
            Emulator.getTexts().register("commands.description.cmd_roomowner", ":roomowner");
            Emulator.getTexts().register("commands.text.cmd_roomowner.error.user", "User not found.");
            Emulator.getTexts().register("commands.text.cmd_roomowner.error.params", "You must put the name of the new owner right after the command.");
            Emulator.getTexts().register("commands.text.cmd_roomowner.wait", "Wait a few moments..");

            // Veto
            Emulator.getTexts().register("commands.description.cmd_rolldice", ":rolldice [amount]");
            Emulator.getTexts().register("commands.cmd_rolldice.keys", "rolldice;rollthebones;rolldices;rolld");
            Emulator.getTexts().register("commands.veto.cmd_rolldice.rolled", "*Rolling %count% dices*");
            Emulator.getTexts().register("commands.description.cmd_closedice", ":closedice [all]");
            Emulator.getTexts().register("commands.cmd_closedice.keys", "closedice;cd;sluitdices");
            Emulator.getTexts().register("commands.veto.cmd_closedice.keywordall", "all");
            Emulator.getTexts().register("commands.veto.cmd_closedice.closed", "*I closed %count% dices*");
            Emulator.getTexts().register("commands.cmd_pay.keys", "pay;transfer");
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

            Emulator.getTexts().register("commands.cmd_staffson.keys", "staffson;stafflist");
            Emulator.getTexts().register("commands.description.cmd_staffson", ":stafflist - Get staff online list");
            Emulator.getTexts().register("commands.text.cmd_staffson", "Online Staff List:");

            Emulator.getTexts().register("commands.cmd_userson.keys", "userson");
            Emulator.getTexts().register("commands.description.cmd_userson", ":userson - Get user online list");
            Emulator.getTexts().register("commands.text.cmd_userson.onroom", "it's in the room");
            Emulator.getTexts().register("commands.text.cmd_userson.onhotelview", "is in the lobby.");
            Emulator.getTexts().register("commands.text.cmd_userson", "Online user listing:");

            Emulator.getTexts().register("commands.cmd_rankalert.keys", "rankalert;ra");
            Emulator.getTexts().register("commands.description.cmd_rankalert", ":rankalert");
            Emulator.getTexts().register("commands.texts.cmd_rankalert.success", "Você alertou %count% usuários.");
            Emulator.getTexts().register("commands.texts.cmd_rankalert.error", "Parâmetros inválidos.");

            Emulator.getTexts().register("commands.cmd_flaguser.keys", "flaguser");
            Emulator.getTexts().register("commands.description.cmd_flaguser", ":flaguser");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.ok.target", "Now you can change your name.");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.ok.client", "Now the user can change their name.");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.error.isyou", "You cannot use this command on yourself.");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.error.user", "User not found.");
            Emulator.getTexts().register("commands.texts.cmd_flaguser.error.params", "Invalid parameters.");

            Emulator.getTexts().register("commands.cmd_builder.keys", "builder");
            Emulator.getTexts().register("commands.description.cmd_builder", ":builder");
            Emulator.getTexts().register("commands.text.cmd_builder.room", "Only the room owner can use this command.");

            Emulator.getTexts().register("commands.cmd_invisiblephb.keys", "invisible;invisivel");
            Emulator.getTexts().register("commands.description.cmd_invisiblephb", ":invisivel - Become invisible");
            Emulator.getTexts().register("commands.texts.cmd_invisiblephb.enabled", "You are now invisible, use the command again to disable.");
            Emulator.getTexts().register("commands.texts.cmd_invisiblephb.disabled", "You are now visible.");

            Emulator.getTexts().register("commands.cmd_blockcmd.keys", "blockcmd");
            Emulator.getTexts().register("commands.description.cmd_blockcmd", ":blockcmd");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.error", "You must use :blockcmd list or :blockcmd <block/unblock> <command>");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.blocked", "The command %command% has been blocked.");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.unlocked", "The command %command% has been unblocked.");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.list", "List of blocked commands in this room:");
            Emulator.getTexts().register("commands.text.cmd_blockcmd.command.error", "That command has been blocked in this room.");

            Emulator.getTexts().register("commands.cmd_update_catalog_phb.keys", "update_catalog");
            Emulator.getTexts().register("commands.description.cmd_update_catalog_phb", ":update_catalog");
            Emulator.getTexts().register("commands.text.cmd_update_catalog_phb.ok", "The catalog has been updated :)");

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

            Emulator.getTexts().register("commands.cmd_loginstaff.keys", "loginstaff;pin;stafflogin;staffpin;staff");
            Emulator.getTexts().register("commands.description.cmd_loginstaff", ":stafflogin [pin");
            Emulator.getTexts().register("commands.text.cmd_loginstaff.error", "You can only use commands after login staff.");
            Emulator.getTexts().register("commands.text.cmd_loginstaff.bubble", "%username% is logged in staff!");
            Emulator.getTexts().register("commands.text.cmd_loginstaff.bubbleError", "%username% missed the password for login staff!");
            Emulator.getTexts().register("commands.text.cmd_loginstaff.commandError", "Try :stafflogin [pin].");

            Emulator.getTexts().register("commands.cmd_goto.keys", "goto;ir");
            Emulator.getTexts().register("commands.description.cmd_goto", ":goto [roomid]");
            Emulator.getTexts().register("commands.texts.cmd_goto.invalid", "Invalid room.");

            Emulator.getTexts().register("commands.cmd_randomuser.keys", "randomuser;sortearuser");
            Emulator.getTexts().register("commands.description.cmd_randomuser", ":randomuser - Pick random online user");
            Emulator.getTexts().register("commands.text.cmd_randomuser.bubble", "%gameclient% raffled user %username%!");
            Emulator.getTexts().register("commands.text.cmd_randomuser.whisper", "You have chosen the user %username%!");

            Emulator.getTexts().register("commands.cmd_roomrandomuser.keys", "roomrandomuser;sortearuserquarto");
            Emulator.getTexts().register("commands.description.cmd_roomrandomuser", ":roomrandomuser - Pick random online user");
            Emulator.getTexts().register("commands.text.cmd_roomrandomuser.bubble", "%gameclient% raffled user %username%!");
            Emulator.getTexts().register("commands.text.cmd_roomrandomuser.whisper", "You have chosen the user %username%!");

        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
