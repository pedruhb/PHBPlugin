package com.eu.habbo.phbplugin.commands;
import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.rooms.RoomUnitEffect;
import com.eu.habbo.habbohotel.users.Habbo;

public class SlimeCommand extends Command {
    public SlimeCommand(String permission, String[] keys)
    {
        super(permission, keys);
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {
        if (strings.length < 2)
            return false;

        Habbo habbo = gameClient.getHabbo().getHabboInfo().getCurrentRoom().getHabbo(strings[1]);

        if(habbo == null){
            return false;
        }

        /// Cooldown
        Integer timestamp = Emulator.getIntUnixTimestamp();
        Integer last_cmd = 0;
        // Verifica se usuário pode executar comando
        if(gameClient.getHabbo().getHabboStats().cache.contains("last_slime")) {
            last_cmd = Integer.parseInt(gameClient.getHabbo().getHabboStats().cache.get("last_slime").toString());
            Integer cooldown = Integer.parseInt(Emulator.getConfig().getValue("commands.cooldown.time.slime"));
            ///Bypass
            if (gameClient.getHabbo().getHabboInfo().getRank().getId() >= Integer.valueOf(Emulator.getConfig().getValue("commands.cooldown.minrank")))
                last_cmd = 0;
            if (timestamp - last_cmd < cooldown) {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.command.cooldown").replace("%segundos%", String.valueOf(((last_cmd + cooldown) - timestamp))));
                return true;
            }
        }
        gameClient.getHabbo().getHabboStats().cache.put("last_slime", timestamp);

        if (habbo != gameClient.getHabbo())
        {
            gameClient.getHabbo().talk(Emulator.getTexts().getValue("fun.cmd_slime.throws").replace("%username%", habbo.getHabboInfo().getUsername()));

            Emulator.getThreading().run(() -> {
                if (gameClient.getHabbo().getHabboInfo().getRiding() != null) {
                    return;
                }

                else if (Emulator.getRandom().nextInt(100) < 20)
                {
                    gameClient.getHabbo().talk(Emulator.getTexts().getValue("fun.cmd_slime.missed").replace("%username%", habbo.getHabboInfo().getUsername()));
                    return;
                }

                gameClient.getHabbo().getHabboInfo().getCurrentRoom().giveEffect(habbo, RoomUnitEffect.SLIMED.getId(), 10);
                habbo.shout(Emulator.getTexts().getValue("fun.cmd_slime.slimed").replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
            }, (int)gameClient.getHabbo().getRoomUnit().getCurrentLocation().distance(habbo.getRoomUnit().getCurrentLocation()) * 100);
        }

        return true;
    }
}

