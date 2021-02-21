package com.eu.habbo.phbplugin.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;

public class SitCommand extends Command {
    public SitCommand() {
        super(null, Emulator.getTexts().getValue("commands.keys.cmd_sit").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] params) throws Exception {

        /// Cooldown
        Integer timestamp = Emulator.getIntUnixTimestamp();
        Integer last_cmd = 0;
        // Verifica se usuário pode executar comando
        if(gameClient.getHabbo().getHabboStats().cache.contains("last_sit")) {
            last_cmd = Integer.parseInt(gameClient.getHabbo().getHabboStats().cache.get("last_sit").toString());
            Integer cooldown = Integer.parseInt(Emulator.getConfig().getValue("commands.cooldown.time.sit"));
            ///Bypass
            if (gameClient.getHabbo().getHabboInfo().getRank().getId() >= Integer.valueOf(Emulator.getConfig().getValue("commands.cooldown.minrank")))
                last_cmd = 0;
            if (timestamp - last_cmd < cooldown) {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("phbplugin.text.command.cooldown").replace("%segundos%", String.valueOf(((last_cmd + cooldown) - timestamp))));
                return true;
            }
        }
        gameClient.getHabbo().getHabboStats().cache.put("last_sit", timestamp);

        if (gameClient.getHabbo().getHabboInfo().getRiding() == null) //TODO Make this an event plugin which fires that can be cancelled
            gameClient.getHabbo().getHabboInfo().getCurrentRoom().makeSit(gameClient.getHabbo());
        return true;
    }
}
