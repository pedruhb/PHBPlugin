package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessage;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.rooms.RoomChatType;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.habboway.nux.NuxAlertComposer;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserTalkComposer;
import com.eu.habbo.messages.outgoing.rooms.users.RoomUserWhisperComposer;
import com.eu.habbo.phbplugin.override_packets.prefixonome.OverrideRoomUserNameChangedComposer;
import com.eu.habbo.plugin.events.users.UserTalkEvent;

public class EmojiCommand extends Command
{
    public EmojiCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception {

        if (!gameClient.getHabbo().getHabboStats().allowTalk())
            return true;

        if (strings.length >= 2) {
            if(strings[1].equals("user")){

                if(strings[2] == null) {
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_emoji.invalido"));
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_emoji.exemplo"));
                    return true;
                }

                if(Emulator.getGameEnvironment().getHabboManager().getHabbo(strings[2]) == null){
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_emoji.user.naoencontrado"));
                    return true;
                }

                String look = Emulator.getGameEnvironment().getHabboManager().getHabbo(strings[2]).getHabboInfo().getLook();

                gameClient.getHabbo().getHabboStats().cache.put("emoji_command", "user");
                gameClient.getHabbo().getHabboStats().cache.put("emoji_value", look);

                ServerMessage prefixMessage = new OverrideRoomUserNameChangedComposer(gameClient.getHabbo(), true).compose();
                ServerMessage clearPrefixMessage = new OverrideRoomUserNameChangedComposer(gameClient.getHabbo()).compose();

                gameClient.sendResponse(prefixMessage);
                gameClient.getHabbo().talk(" ");
                gameClient.sendResponse(clearPrefixMessage);

                return true;

            }  if(strings[1].equals("lista")) {
                gameClient.sendResponse(new NuxAlertComposer(Emulator.getConfig().getValue("phbplugin.command.emoji.lista")));
                return true;
            }
            else {

                if(strings[1].equals("user"))
                    return true;

                Integer emojiId = Integer.parseInt(strings[1]);

                if(emojiId == null){
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_emoji.invalido"));
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_emoji.exemplo"));
                    return true;
                }

                if(emojiId < 1 || emojiId > Emulator.getConfig().getInt("phbplugin.command.emoji.limite")) {
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_emoji.invalido"));
                    gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_emoji.exemplo"));
                    return true;
                }

                gameClient.getHabbo().getHabboStats().cache.put("emoji_command", "emoji");
                gameClient.getHabbo().getHabboStats().cache.put("emoji_value", emojiId);

                ServerMessage prefixMessage = new OverrideRoomUserNameChangedComposer(gameClient.getHabbo(), true).compose();
                ServerMessage clearPrefixMessage = new OverrideRoomUserNameChangedComposer(gameClient.getHabbo()).compose();

                gameClient.sendResponse(prefixMessage);
                gameClient.getHabbo().talk(" ");
                gameClient.sendResponse(clearPrefixMessage);

            }
        } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_emoji.invalido"));
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.texts.cmd_emoji.exemplo"));
        }
        return true;
    }
}