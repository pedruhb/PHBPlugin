package com.eu.habbo.phbplugin.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.CommandHandler;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.commands.*;
import com.eu.habbo.phbplugin.rconcommands.DesligarEmuladorCommand;
import com.eu.habbo.phbplugin.rconcommands.ObtemInformacoesCommand;
import com.eu.habbo.phbplugin.rconcommands.ReiniciarEmuladorCommand;
import com.eu.habbo.phbplugin.rconcommands.ResponderMencaoCommand;
import com.eu.habbo.phbplugin.websockets.outgoing.common.YoutubeMusicComposer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadPlayerCommands {
    private static final Logger LOGGER = LoggerFactory.getLogger(PHBPlugin.class);

    public static void loadPlayerCommands() {
        try {
            LOGGER.info("[PHB Plugin] - Carregando comandos do hotel...");
            /// Hotel Commands
            CommandHandler.addCommand(new NukeCommand("cmd_nuke", Emulator.getTexts().getValue("fun.cmd_nuke.keys").split(";")));
            CommandHandler.addCommand(new HugCommand("cmd_hug", Emulator.getTexts().getValue("fun.cmd_hug.keys").split(";")));
            CommandHandler.addCommand(new SlimeCommand("cmd_slime", Emulator.getTexts().getValue("fun.cmd_slime.keys").split(";")));
            CommandHandler.addCommand(new AfkCommand("cmd_afk", Emulator.getTexts().getValue("fun.cmd_afk.keys").split(";")));
            CommandHandler.addCommand(new TeleportToMeCommand("cmd_tptome", Emulator.getTexts().getValue("fun.cmd_tptome.keys").split(";")));
            CommandHandler.addCommand(new SuperPullCommand("cmd_superpull", Emulator.getTexts().getValue("fun.cmd_superpull.keys").split(";")));
            CommandHandler.addCommand(new SuperPushCommand("cmd_superpush", Emulator.getTexts().getValue("fun.cmd_superpush.keys").split(";")));
            CommandHandler.addCommand(new EventAlertSocketCommand("cmd_eventalert", Emulator.getTexts().getValue("fun.cmd_eventalert.keys").split(";")));
            CommandHandler.addCommand(new PremiarCommand("cmd_premiar", Emulator.getTexts().getValue("fun.cmd_premiar.keys").split(";")));
            CommandHandler.addCommand(new RoomVideoSocketCommand("cmd_roomvideo", Emulator.getTexts().getValue("fun.cmd_roomvideo.keys").split(";")));
            CommandHandler.addCommand(new SexCommand("cmd_sexo", Emulator.getTexts().getValue("fun.cmd_sexo.keys").split(";")));
            CommandHandler.addCommand(new BeijarCommand("cmd_beijar", Emulator.getTexts().getValue("fun.cmd_beijar.keys").split(";")));
            CommandHandler.addCommand(new OpenRoomCommand("cmd_abrirquarto", Emulator.getTexts().getValue("fun.cmd_abrirquarto.keys").split(";")));
            CommandHandler.addCommand(new CloseRoomCommand("cmd_fecharquarto", Emulator.getTexts().getValue("fun.cmd_fecharquarto.keys").split(";")));
            CommandHandler.addCommand(new PrefixoCommand("cmd_prefixo", Emulator.getTexts().getValue("fun.cmd_prefixo.keys").split(";")));
            CommandHandler.addCommand(new PrefixoCorCommand("cmd_prefixocor", Emulator.getTexts().getValue("fun.cmd_prefixocor.keys").split(";")));
            CommandHandler.addCommand(new CorNomeCommand("cmd_nomecor", Emulator.getTexts().getValue("fun.cmd_nomecor.keys").split(";")));
            CommandHandler.addCommand(new LoteriaComprarCommand("cmd_loteriacomprar", Emulator.getTexts().getValue("fun.cmd_loteriacomprar.keys").split(";")));
            CommandHandler.addCommand(new LoteriaCommand("cmd_loteria", Emulator.getTexts().getValue("fun.cmd_loteria.keys").split(";")));
            CommandHandler.addCommand(new HotelVideoSocketCommand("cmd_hotelvideo", Emulator.getTexts().getValue("fun.cmd_hotelvideo.keys").split(";")));
            CommandHandler.addCommand(new DisableEventAlertCommand("cmd_eventosoff", Emulator.getTexts().getValue("fun.cmd_eventosoff.keys").split(";")));
            CommandHandler.addCommand(new CataLTDCommand("cmd_cataltd", Emulator.getTexts().getValue("fun.cmd_cataltd.keys").split(";")));
            CommandHandler.addCommand(new GiveCreditsCommand("cmd_givecredits", Emulator.getTexts().getValue("fun.cmd_givecredits.keys").split(";")));
            CommandHandler.addCommand(new GivePointsCommand("cmd_givepoints", Emulator.getTexts().getValue("fun.cmd_givepoints.keys").split(";")));
            CommandHandler.addCommand(new SetRoomAsPublicRoomCommand("cmd_roompublic", Emulator.getTexts().getValue("commands.keys.cmd_roompublic").split(";")));
            CommandHandler.addCommand(new EmptyInventoryPHBCommand("cmd_emptyphb", Emulator.getTexts().getValue("commands.keys.cmd_emptyphb").split(";")));
            CommandHandler.addCommand(new FurniDataCommand("cmd_furnidata", Emulator.getTexts().getValue("furnidata.cmd_furnidata.keys").split(";")));
            CommandHandler.addCommand(new AmarrarCommand("cmd_amarrar", Emulator.getTexts().getValue("commands.keys.cmd_amarrar").split(";")));
            CommandHandler.addCommand(new BaterCommand("cmd_bater", Emulator.getTexts().getValue("commands.keys.cmd_bater").split(";")));
            CommandHandler.addCommand(new OndeTaCommand("cmd_ondeta", Emulator.getTexts().getValue("commands.keys.cmd_ondeta").split(";")));
            CommandHandler.addCommand(new DisableSexCommand("cmd_disablesex", Emulator.getTexts().getValue("commands.keys.cmd_disablesex").split(";")));
            CommandHandler.addCommand(new AboutCommand());
            CommandHandler.addCommand(new PHBPluginCommand());
            CommandHandler.addCommand(new RoomImageSocketCommand("cmd_roomimage", Emulator.getTexts().getValue("commands.keys.cmd_roomimage").split(";")));
            CommandHandler.addCommand(new HotelImageSocketCommand("cmd_hotelimage", Emulator.getTexts().getValue("commands.keys.cmd_hotelimage").split(";")));
            CommandHandler.addCommand(new ColorADDCommand("cmd_coloradd", Emulator.getTexts().getValue("commands.keys.cmd_coloradd").split(";")));
            CommandHandler.addCommand(new CorTextoCommand("cmd_cortexto", Emulator.getTexts().getValue("commands.keys.cmd_cortexto").split(";")));
            CommandHandler.addCommand(new BemVindoCommand("cmd_bemvindo", Emulator.getTexts().getValue("commands.keys.cmd_bemvindo").split(";")));
            CommandHandler.addCommand(new SellRoomCommand("cmd_sellroom", Emulator.getTexts().getValue("phbplugin.rosie.sellroom.keys").split(";")));
            CommandHandler.addCommand(new BuyRoomCommand("cmd_buyroom", Emulator.getTexts().getValue("phbplugin.rosie.buyroom.keys").split(";")));
            CommandHandler.addCommand(new ViewFakesCommand("cmd_viewfakes", Emulator.getTexts().getValue("commands.keys.cmd_viewfakes").split(";")));
            CommandHandler.addCommand(new DjCommand("cmd_dj", Emulator.getTexts().getValue("commands.keys.cmd_dj").split(";")));
            CommandHandler.addCommand(new EditItemCommand("cmd_editaritem", Emulator.getTexts().getValue("commands.keys.cmd_editaritem").split(";")));
            CommandHandler.addCommand(new LayCommand("cmd_layphb", Emulator.getTexts().getValue("commands.keys.cmd_layphb").split(";")));
            CommandHandler.addCommand(new TeleportRoomToMeCommand("cmd_tproom", Emulator.getTexts().getValue("commands.keys.cmd_tproom").split(";")));
            CommandHandler.addCommand(new SitCommand());
            CommandHandler.addCommand(new MudarDonoDoQuartoCommand("cmd_mudardono", Emulator.getTexts().getValue("commands.keys.cmd_mudardono").split(";")));
            CommandHandler.addCommand(new EmojiCommand("cmd_emoji", Emulator.getTexts().getValue("commands.keys.cmd_emoji").split(";")));
            CommandHandler.addCommand(new CholaMaisCommand());
            CommandHandler.addCommand(new RollDiceCommand("cmd_rolldice", Emulator.getTexts().getValue("phbplugin.veto.cmd_rolldice.keys").split(";")));
            CommandHandler.addCommand(new CloseDiceCommand("cmd_closedice", Emulator.getTexts().getValue("phbplugin.veto.cmd_closedice.keys").split(";")));
            CommandHandler.addCommand(new PayCommand("cmd_pay", Emulator.getTexts().getValue("phbplugin.veto.cmd_pay.keys").split(";")));
            CommandHandler.addCommand(new StaffsOnCommand("cmd_staffson", Emulator.getTexts().getValue("commands.keys.cmd_staffson").split(";")));
            CommandHandler.addCommand(new UsersOnCommand("cmd_userson", Emulator.getTexts().getValue("commands.keys.cmd_userson").split(";")));
            CommandHandler.addCommand(new RankAlertCommand("cmd_rankalert", Emulator.getTexts().getValue("commands.keys.cmd_rankalert").split(";")));
            CommandHandler.addCommand(new UserInfoCommand());
            CommandHandler.addCommand(new ViewInventoryCommand("cmd_inv", Emulator.getTexts().getValue("commands.keys.cmd_inv").split(";")));
            CommandHandler.addCommand(new FlagUserCommand("cmd_inv", Emulator.getTexts().getValue("commands.keys.cmd_flaguser").split(";")));
            CommandHandler.addCommand(new BuilderCommand("cmd_builder", Emulator.getTexts().getValue("commands.keys.cmd_builder").split(";")));
            CommandHandler.addCommand(new InvisibleCommand("cmd_invisiblephb", Emulator.getTexts().getValue("commands.keys.cmd_invisiblephb").split(";")));
            CommandHandler.addCommand(new BlockCMDCommand("cmd_blockcmd", Emulator.getTexts().getValue("commands.keys.cmd_blockcmd").split(";")));
            CommandHandler.addCommand(new UpdateCatalogCommand("cmd_update_catalog_phb", Emulator.getTexts().getValue("commands.keys.cmd_update_catalog_phb").split(";")));
            CommandHandler.addCommand(new NitroCommand("cmd_nitro", Emulator.getTexts().getValue("commands.keys.cmd_nitro").split(";")));
            CommandHandler.addCommand(new YoutubeCommand("cmd_youtube", Emulator.getTexts().getValue("commands.keys.cmd_youtube").split(";")));
            CommandHandler.addCommand(new RoomCooldownCommand("cmd_roomcooldown", Emulator.getTexts().getValue("commands.keys.cmd_roomcooldown").split(";")));
            CommandHandler.addCommand(new PromocaoPremiarCommand("cmd_pontopromo", Emulator.getTexts().getValue("commands.keys.cmd_pontopromo").split(";")));
            CommandHandler.addCommand(new GiveAchievementScore("cmd_giveachievement", Emulator.getTexts().getValue("commands.keys.cmd_giveachievement").split(";")));
            CommandHandler.addCommand(new GetRoomRandomUser("cmd_roomrandomuser", Emulator.getTexts().getValue("commands.keys.cmd_roomrandomuser").split(";")));
            CommandHandler.addCommand(new GetHotelRandomUser("cmd_randomuser", Emulator.getTexts().getValue("commands.keys.cmd_randomuser").split(";")));
            CommandHandler.addCommand(new ShowOnlinesCommand("cmd_onlines", Emulator.getTexts().getValue("commands.keys.cmd_onlines").split(";")));
            CommandHandler.addCommand(new AddVideoYoutubeTvCommand("cmd_addvideo", Emulator.getTexts().getValue("commands.keys.cmd_addvideo").split(";")));
            CommandHandler.addCommand(new YoutubeTVPlaylistManagerCommand("cmd_gerenciartv", Emulator.getTexts().getValue("commands.keys.cmd_gerenciartv").split(";")));
            CommandHandler.addCommand(new RoomYoutubeMusicSocketCommand("cmd_youtubemusic", Emulator.getTexts().getValue("commands.keys.cmd_youtubemusic").split(";")));
            CommandHandler.addCommand(new RoomOpenIframePopUpCommand("cmd_roomiframe", Emulator.getTexts().getValue("commands.keys.cmd_roomiframe").split(";")));
            CommandHandler.addCommand(new HotelOpenIframePopUpCommand("cmd_hoteliframe", Emulator.getTexts().getValue("commands.keys.cmd_hoteliframe").split(";")));
            CommandHandler.addCommand(new LoginStaffCommand("cmd_loginstaff", Emulator.getTexts().getValue("commands.keys.cmd_loginstaff").split(";")));
            CommandHandler.addCommand(new GoToRoomCommand("cmd_goto", Emulator.getTexts().getValue("commands.keys.cmd_goto").split(";")));

            /// Rcon Commands
            LOGGER.info("[PHB Plugin] - Carregando comandos rcon...");
            Emulator.getRconServer().addRCONMessage("respondermencao", (Class)ResponderMencaoCommand.class);
            Emulator.getRconServer().addRCONMessage("desligar", (Class) DesligarEmuladorCommand.class);
            Emulator.getRconServer().addRCONMessage("reiniciar", (Class) ReiniciarEmuladorCommand.class);
            Emulator.getRconServer().addRCONMessage("serverinfo", (Class) ObtemInformacoesCommand.class);
            Emulator.getRconServer().addRCONMessage("cataltd", (Class) com.eu.habbo.phbplugin.rconcommands.CataLTDCommand.class);


        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
