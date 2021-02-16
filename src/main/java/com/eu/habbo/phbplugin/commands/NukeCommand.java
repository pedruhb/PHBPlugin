package com.eu.habbo.phbplugin.commands;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomUnitEffect;
import com.eu.habbo.habbohotel.users.Habbo;

public class NukeCommand extends Command
{
    public NukeCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {
        if (strings.length < 2)
        {
            gameClient.getHabbo().talk(Emulator.getTexts().getValue("habbo.not.found"));
            return false;
        }

        Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);
        if (habbo == null)
        {
            gameClient.getHabbo().talk(Emulator.getTexts().getValue("habbo.not.found"));
            return false;
        }

        if (habbo.getHabboInfo().getId() == gameClient.getHabbo().getHabboInfo().getId())
        {
            gameClient.getHabbo().talk(Emulator.getTexts().getValue("fun.nuke.self"));
            return false;
        }
        if (gameClient.getHabbo().getHabboInfo().getRiding() != null) {
            return false;
        }

        /// Cooldown
        Integer timestamp = Emulator.getIntUnixTimestamp();
        Integer last_cmd = 0;
        // Verifica se usuário pode executar comando
        if(gameClient.getHabbo().getHabboStats().cache.contains("last_nuke")) {
            last_cmd = Integer.parseInt(gameClient.getHabbo().getHabboStats().cache.get("last_nuke").toString());
            Integer cooldown = Integer.parseInt(Emulator.getConfig().getValue("commands.cooldown.time.nuke"));
            ///Bypass
            if (gameClient.getHabbo().getHabboInfo().getRank().getId() >= Integer.valueOf(Emulator.getConfig().getValue("commands.cooldown.minrank")))
                last_cmd = 0;
            if (timestamp - last_cmd < cooldown) {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.command.cooldown").replace("%segundos%", String.valueOf(((last_cmd + cooldown) - timestamp))));
                return true;
            }
        }
        gameClient.getHabbo().getHabboStats().cache.put("last_nuke", timestamp);

        gameClient.getHabbo().talk(Emulator.getTexts().getValue("fun.nuke.action").replace("%username%", habbo.getHabboInfo().getUsername()));

        Emulator.getThreading().run(() -> {
            gameClient.getHabbo().getHabboInfo().getCurrentRoom().giveEffect(habbo, RoomUnitEffect.NINJADISAPPEAR.getId(), 10);
            habbo.shout(Emulator.getTexts().getValue("fun.nuke.nuked").replace("%username%", habbo.getHabboInfo().getUsername()));
        }, 500);

        return true;
    }
}

