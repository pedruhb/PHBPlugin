package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.habbohotel.users.Habbo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PayCommand extends Command
{
    public PayCommand() {
        super("cmd_pay", Emulator.getTexts().getValue("commands.cmd_pay.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {

        if(!gameClient.getHabbo().getHabboStats().allowTrade()){
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.veto.tradebanned"));
            return false;
        }

        if (strings.length < 4)
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.veto.cmd_pay.incorrect.usage"));
            return true;
        }

        Habbo habbo = Emulator.getGameEnvironment().getHabboManager().getHabbo(strings[1]);
        if (habbo == null)
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("generic.habbo.notfound"));
            return true;
        }

        if (habbo.getHabboInfo().getId() == gameClient.getHabbo().getHabboInfo().getId())
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.veto.cmd_pay.self"));
            return true;
        }

        int amount = 0;
        int type = -1;
        boolean valid = true;
        try
        {
            amount = Integer.valueOf(strings[2]);
        }
        catch (Exception e)
        {
            valid = false;
        }

        if (!valid || amount <= 0)
        {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.veto.cmd_pay.invalid_amount"));
            return true;
        }

        if (strings[3].equalsIgnoreCase("credits") || strings[3].equalsIgnoreCase("coins") || strings[3].equalsIgnoreCase("moedas"))
        {
            if (gameClient.getHabbo().getHabboInfo().getCredits() >= amount)
            {
                habbo.giveCredits(amount);
                gameClient.getHabbo().giveCredits(-amount);
            }
            else
            {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.veto.cmd_pay.not_enough").replace("%amount%", amount + "").replace("%type%", strings[3]).replace("%username%", habbo.getHabboInfo().getUsername()));
                return true;
            }
        }
        else
        {
            boolean found = false;
            String currency = "";
            for (String s : Emulator.getConfig().getValue("seasonal.currency.names").split(";"))
            {
                if (s.equalsIgnoreCase(strings[3]) || (strings[3].startsWith(s) && Math.abs(s.length() - strings[3].length()) < 3))
                {
                    currency = s;
                    found = true;
                    break;
                }
            }

            if (found) {
                type = Emulator.getConfig().getInt("seasonal.currency." + currency, -1);
            }

            if (!found || type == -1)
            {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.veto.cmd_pay.invalid_type").replace("%type%", strings[3]));
                return true;
            }

            if (gameClient.getHabbo().getHabboInfo().getCurrencyAmount(type) >= amount)
            {
                habbo.givePoints(type, amount);
                gameClient.getHabbo().givePoints(type, -amount);
            }
            else
            {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.veto.cmd_pay.not_enough").replace("%amount%", amount + "").replace("%type%", strings[3]).replace("%username%", habbo.getHabboInfo().getUsername()));
                return true;
            }
        }

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection(); PreparedStatement statement = connection.prepareStatement("INSERT INTO `phbplugin_paylogs` (`user_envia`, `user_recebe`, `valor`, `currency`, `time`) VALUES (?, ?, ?, ?, ?);")) {
            statement.setInt(1, gameClient.getHabbo().getHabboInfo().getId());
            statement.setInt(2, habbo.getHabboInfo().getId());
            statement.setInt(3, amount);
            statement.setInt(4, type);
            statement.setInt(5, Emulator.getIntUnixTimestamp());
            statement.executeUpdate();
        } catch (SQLException e) {
        }

        habbo.whisper(Emulator.getTexts().getValue("commands.veto.cmd_pay.received").replace("%amount%", amount + "").replace("%type%", strings[3]).replace("%username%", gameClient.getHabbo().getHabboInfo().getUsername()));
        gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.veto.cmd_pay.transferred").replace("%amount%", amount + "").replace("%type%", strings[3]).replace("%username%", habbo.getHabboInfo().getUsername()));
        return true;
    }
}
