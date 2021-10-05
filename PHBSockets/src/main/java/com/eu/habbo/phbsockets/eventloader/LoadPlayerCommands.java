package com.eu.habbo.phbsockets.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.CommandHandler;
import com.eu.habbo.phbsockets.Main;
import com.eu.habbo.phbsockets.commands.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadPlayerCommands {
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void loadPlayerCommands() {
        try {
            LOGGER.info("[PHBSockets] - Loading commands...");
            CommandHandler.addCommand(new EventAlertSocketCommand("cmd_eventalert", Emulator.getTexts().getValue("fun.cmd_eventalert.keys").split(";")));
            CommandHandler.addCommand(new RoomVideoSocketCommand("cmd_roomvideo", Emulator.getTexts().getValue("fun.cmd_roomvideo.keys").split(";")));
            CommandHandler.addCommand(new HotelVideoSocketCommand("cmd_hotelvideo", Emulator.getTexts().getValue("fun.cmd_hotelvideo.keys").split(";")));
            CommandHandler.addCommand(new FurniDataCommand("cmd_furnidata", Emulator.getTexts().getValue("furnidata.cmd_furnidata.keys").split(";")));
            CommandHandler.addCommand(new RoomImageSocketCommand("cmd_roomimage", Emulator.getTexts().getValue("commands.keys.cmd_roomimage").split(";")));
            CommandHandler.addCommand(new HotelImageSocketCommand("cmd_hotelimage", Emulator.getTexts().getValue("commands.keys.cmd_hotelimage").split(";")));
            CommandHandler.addCommand(new ColorADDCommand("cmd_coloradd", Emulator.getTexts().getValue("commands.keys.cmd_coloradd").split(";")));
            CommandHandler.addCommand(new EditItemCommand("cmd_edititem", Emulator.getTexts().getValue("commands.keys.cmd_editaritem").split(";")));
            CommandHandler.addCommand(new CholaMaisCommand());
            CommandHandler.addCommand(new YoutubeCommand("cmd_youtube", Emulator.getTexts().getValue("commands.keys.cmd_youtube").split(";")));
            CommandHandler.addCommand(new AddVideoYoutubeTvCommand("cmd_addvideo_youtubetv", Emulator.getTexts().getValue("commands.keys.cmd_addvideo").split(";")));
            CommandHandler.addCommand(new YoutubeTVPlaylistManagerCommand("cmd_manage_youtubetv", Emulator.getTexts().getValue("commands.keys.cmd_gerenciartv").split(";")));
            CommandHandler.addCommand(new RoomYoutubeMusicSocketCommand("cmd_youtubemusic", Emulator.getTexts().getValue("commands.keys.cmd_youtubemusic").split(";")));
            CommandHandler.addCommand(new RoomOpenIframePopUpCommand("cmd_roomiframe", Emulator.getTexts().getValue("commands.keys.cmd_roomiframe").split(";")));
            CommandHandler.addCommand(new HotelOpenIframePopUpCommand("cmd_hoteliframe", Emulator.getTexts().getValue("commands.keys.cmd_hoteliframe").split(";")));
            CommandHandler.addCommand(new DisableEventAlertCommand("cmd_disablealertevent", Emulator.getTexts().getValue("commands.keys.cmd_hoteliframe").split(";")));
        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
