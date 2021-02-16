package com.eu.habbo.phbplugin.wireds.effects;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.items.Item;
import com.eu.habbo.habbohotel.items.interactions.InteractionWiredEffect;
import com.eu.habbo.habbohotel.items.interactions.InteractionWiredTrigger;
import com.eu.habbo.habbohotel.permissions.Permission;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.habbohotel.rooms.RoomChatMessageBubbles;
import com.eu.habbo.habbohotel.rooms.RoomUnit;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.habbohotel.wired.WiredEffectType;
import com.eu.habbo.messages.ClientMessage;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.phbplugin.PHBPlugin;
import com.eu.habbo.phbplugin.websockets.outgoing.OutgoingWebMessage;
import com.eu.habbo.phbplugin.websockets.outgoing.common.ImageComposer;
import com.eu.habbo.phbplugin.websockets.outgoing.common.VideoComposer;
import com.eu.habbo.phbplugin.wireds.WiredHandler;
import gnu.trove.procedure.TObjectProcedure;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WiredEffectSendUserVideoImage extends InteractionWiredEffect {
    public static final WiredEffectType type = WiredEffectType.SHOW_MESSAGE;

    protected String message = "";

    public WiredEffectSendUserVideoImage(ResultSet set, Item baseItem) throws SQLException {
        super(set, baseItem);
    }

    public WiredEffectSendUserVideoImage(int id, int userId, Item item, String extradata, int limitedStack, int limitedSells) {
        super(id, userId, item, extradata, limitedStack, limitedSells);
    }

    @Override
    public void serializeWiredData(ServerMessage message, Room room) {
        message.appendBoolean(false);
        message.appendInt(0);
        message.appendInt(0);
        message.appendInt(this.getBaseItem().getSpriteId());
        message.appendInt(this.getId());
        message.appendString(this.message);
        message.appendInt(0);
        message.appendInt(0);
        message.appendInt(type.code);
        message.appendInt(this.getDelay());

        if (this.requiresTriggeringUser()) {
            List<Integer> invalidTriggers = new ArrayList<>();
            room.getRoomSpecialTypes().getTriggers(this.getX(), this.getY()).forEach(new TObjectProcedure<InteractionWiredTrigger>() {
                @Override
                public boolean execute(InteractionWiredTrigger object) {
                    if (!object.isTriggeredByRoomUnit()) {
                        invalidTriggers.add(object.getBaseItem().getSpriteId());
                    }
                    return true;
                }
            });
            message.appendInt(invalidTriggers.size());
            for (Integer i : invalidTriggers) {
                message.appendInt(i);
            }
        } else {
            message.appendInt(0);
        }
    }

    @Override
    public boolean saveData(ClientMessage packet, GameClient gameClient)  {
        packet.readInt();

        String message = packet.readString();

        if(gameClient.getHabbo() == null || !gameClient.getHabbo().hasPermission(Permission.ACC_SUPERWIRED)) {
            message = Emulator.getGameEnvironment().getWordFilter().filter(message, null);
            message = message.substring(0, Math.min(message.length(), Emulator.getConfig().getInt("hotel.wired.message.max_length", 100)));
        }

        packet.readInt();

        int delay = packet.readInt();

        if(delay > Emulator.getConfig().getInt("hotel.wired.max_delay", 20))
            System.out.println("Delay too long");

        this.message = message;
        this.setDelay(delay);
        return true;
    }

    @Override
    public boolean execute(RoomUnit roomUnit, Room room, Object[] stuff) {
        if (this.message.length() > 0) {
            if (roomUnit != null) {
                Habbo habbo = room.getHabbo(roomUnit);

                if (habbo != null) {

                    String videolink = message.replace("http://", "https://");
                    String VideoId = "";
                    OutgoingWebMessage enviar = null;

                    /// Youtube JSON
                    if (videolink.contains("https://www.youtube.com/watch?v=") || videolink.contains("https://youtu.be/")) {
                        /// Obtem o ID do vídeo
                        if (videolink.contains("https://www.youtube.com/watch?v=")) {
                            VideoId = videolink.replace("https://www.youtube.com/watch?v=", "");
                            VideoId = VideoId.split("&")[0];
                        } else if (videolink.contains("https://youtu.be/")) {
                            VideoId = videolink.replace("https://youtu.be/", "");
                        }
                        enviar = new VideoComposer("youtube", VideoId);
                    }
                    /// Twitch JSON
                    else if (videolink.contains("https://www.twitch.tv/")) {
                        /// Obtem o ID do vídeo
                        VideoId = videolink.replace("https://www.twitch.tv/", "");
                        enviar = new VideoComposer("twitch", VideoId);
                    }
                    /// Facebook JSON
                    else if (videolink.contains("facebook.com") && videolink.contains("videos/")) {
                        enviar = new VideoComposer("facebook", videolink);
                    }
                    /// PornHUB JSON
                    else if (videolink.contains("pornhub.com")) {
                        VideoId = videolink.replace("https://www.pornhub.com/view_video.php?viewkey=", "").replace("https://pt.pornhub.com/view_video.php?viewkey=", "");
                        enviar = new VideoComposer("pornhub", VideoId);
                    }
                    /// Xvideos JSON
                    else if (videolink.contains("xvideos.com")) {
                        VideoId = videolink.replace("https://www.xvideos.com/video", "").replace("http://www.xvideos.com/video", "");
                        String VideoXVID = VideoId.split("/")[0];
                        enviar = new VideoComposer("xvideos", VideoXVID);
                    }

                        if (enviar != null) {
                            try {
                                PHBPlugin.sendWSForUser(enviar, habbo);
                            } catch (InterruptedException e) {
                                habbo.whisper(Emulator.getTexts().getValue("commands.description.cmd_roomvideo.error"));
                            }
                        } else {
                            if(videolink.contains("png") || videolink.contains("gif") || videolink.contains("jpg")){
                                try {
                                    PHBPlugin.sendWSForUser(new ImageComposer(videolink),habbo);
                                } catch (InterruptedException e) {
                                    habbo.whisper(Emulator.getTexts().getValue("commands.description.cmd_roomvideo.error"));
                                }
                            }
                            else
                            habbo.whisper(Emulator.getTexts().getValue("commands.description.cmd_roomvideo.error"));
                        }

                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public String getWiredData() {
        return WiredHandler.getGsonBuilder().create().toJson(new JsonData(this.message, this.getDelay()));
    }

    @Override
    public void loadWiredData(ResultSet set, Room room) throws SQLException {
        String wiredData = set.getString("wired_data");

        if(wiredData.startsWith("{")) {
            JsonData data = WiredHandler.getGsonBuilder().create().fromJson(wiredData, JsonData.class);
            this.setDelay(data.delay);
            this.message = data.message;
        }
        else {
            this.message = "";

            if (wiredData.split("\t").length >= 2) {
                super.setDelay(Integer.valueOf(wiredData.split("\t")[0]));
                this.message = wiredData.split("\t")[1];
            }

            this.needsUpdate(true);
        }
    }

    @Override
    public void onPickUp() {
        this.message = "";
        this.setDelay(0);
    }

    @Override
    public WiredEffectType getType() {
        return type;
    }

    @Override
    public boolean requiresTriggeringUser() {
        return true;
    }

    static class JsonData {
        String message;
        int delay;

        public JsonData(String message, int delay) {
            this.message = message;
            this.delay = delay;
        }
    }
}
