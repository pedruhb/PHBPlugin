package com.eu.habbo.phbplugin.prefixonome;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.rooms.Room;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.outgoing.MessageComposer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OverrideRoomUserNameChangedComposer extends MessageComposer {

    private final Habbo habbo;
    private boolean includeChanges;
    private final String name;

    public OverrideRoomUserNameChangedComposer(final Habbo habbo) {
        this.habbo = habbo;
        this.includeChanges = false;
        this.name = habbo.getHabboInfo().getUsername();
    }

    public OverrideRoomUserNameChangedComposer(final Habbo habbo, final boolean includeChanges) {

        String Prefixo = habbo.getHabboStats().cache.get("prefixo").toString();
        String CorNome = habbo.getHabboStats().cache.get("nome_cor").toString();
        String CorPrefixo = habbo.getHabboStats().cache.get("prefixo_cor").toString();
        String PrefixoFinal = "";
        String Username = habbo.getHabboInfo().getUsername();

        if(Prefixo.equals("off")){
        } else {
            if(CorPrefixo.equals("off")){
                PrefixoFinal = "["+Prefixo+"] ";
            } else {
                PrefixoFinal = "<font color='"+CorPrefixo+"'>["+Prefixo+"]</font> ";
            }
        }
        if(CorNome.equals("off")){
           Username = Username;
        } else {
            Username = "<font color='"+CorNome+"'>"+Username+"</font>";
        }

        this.habbo = habbo;
        this.includeChanges = includeChanges;
        this.name = PrefixoFinal+Username;
    }

    @Override
    protected ServerMessage composeInternal() {
        return null;
    }

    public ServerMessage compose() {
        this.response.init(2182);
        this.response.appendInt(Integer.valueOf(this.habbo.getHabboInfo().getId()));
        this.response.appendInt(Integer.valueOf(this.habbo.getRoomUnit().getId()));
        this.response.appendString(name);
        return this.response;
    }


}
