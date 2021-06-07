package com.eu.habbo.phbplugin.override_packets.prefixonome;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.messages.outgoing.MessageComposer;

import java.util.Random;

public class OverrideRoomUserNameChangedComposer extends MessageComposer {
    private final Habbo habbo;
    private final boolean includeChanges;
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

        if(Prefixo == null)
            Prefixo = "";

        if(CorNome == null)
            CorNome = "";

        if(CorPrefixo == null)
            CorPrefixo = "";

        if(!Prefixo.equals("off")){
            if(CorPrefixo.equals("off")){
                PrefixoFinal = "["+Prefixo+"] ";
            } else if(CorPrefixo.contains("rainbow")){
                String newPrefixo = "";
                for (int i = 0;i < Prefixo.length(); i++){
                    newPrefixo += "<font color='"+gerarCorAleatoria()+"'>"+Prefixo.charAt(i)+"</font>";
                }
                PrefixoFinal = "<font color='"+gerarCorAleatoria()+"'>["+newPrefixo+"]</font> ";
            } else if(CorPrefixo.equals("aleatorio")){
                PrefixoFinal = "<font color='"+gerarCorAleatoria()+"'>["+Prefixo+"]</font> ";
            } else {
                PrefixoFinal = "<font color='"+CorPrefixo+"'>["+Prefixo+"]</font> ";
            }
        }

        /// Cores de nome
        if(CorNome.contains("rainbow")){
            String newUsername = "";
            for (int i = 0;i < Username.length(); i++){
                newUsername += "<font color='"+gerarCorAleatoria()+"'>"+Username.charAt(i)+"</font>";
            }
            Username = newUsername;
        } else if(CorNome.equals("aleatorio")){
            Username = "<font color='"+gerarCorAleatoria()+"'>"+Username+"</font>";
        } else  if(CorNome.equals("off")){
           Username = Username;
        } else {
            Username = "<font color='"+CorNome+"'>"+Username+"</font>";
        }


        this.habbo = habbo;
        this.includeChanges = includeChanges;

        if(habbo.getHabboStats().cache.containsKey("emoji_command")) {

            if(habbo.getHabboStats().cache.get("emoji_command").equals("emoji")) {
                this.name = "<img src='"+ Emulator.getConfig().getValue("phbplugin.command.emoji.url").replace("%id%", habbo.getHabboStats().cache.get("emoji_value").toString())+"' height='"+Emulator.getConfig().getInt("phbplugin.command.emoji.tamanho")+"' width='"+Emulator.getConfig().getInt("phbplugin.command.emoji.tamanho")+"'><br><br>         ";
            }
            else {
                this.name = "<img src='"+ Emulator.getConfig().getValue("phbplugin.command.emoji.user.url").replace("%look%", habbo.getHabboStats().cache.get("emoji_value").toString()) +"'>                            <br><br><br><br><br>                      ";
            }

            habbo.getHabboStats().cache.remove("emoji_command");
            habbo.getHabboStats().cache.remove("emoji_value");

        } else {
            this.name = PrefixoFinal+Username;
        }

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

    private String gerarCorAleatoria(){
        Random random = new Random();
        int nextInt = random.nextInt(0xffffff + 1);
        return String.format("#%06x", nextInt);
    }

}