package com.eu.habbo.phbcommands.commands;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.commands.CommandHandler;
import com.eu.habbo.habbohotel.gameclients.GameClient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BlockCMDCommand extends Command
{
    public BlockCMDCommand() {
        super("cmd_blockcmd", Emulator.getTexts().getValue("commands.cmd_blockcmd.keys").split(";"));
    }

    @Override
    public boolean handle(GameClient gameClient, String[] strings) throws Exception
    {
        if (strings.length < 2) {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_blockcmd.error"));
            return true;
        }
        String opcao = strings[1];
        if(opcao.equals("lista") || opcao.equals("list")) {
            StringBuilder message = new StringBuilder(Emulator.getTexts().getValue("commands.text.cmd_blockcmd.list"));
            message.append("\r");
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("SELECT * FROM phbplugin_roomblockcmd WHERE room_id = ? GROUP BY comando;")) {
                statement.setInt(1, gameClient.getHabbo().getHabboInfo().getCurrentRoom().getId());
                try (ResultSet set = statement.executeQuery()) {
                    while (set.next()) {
                        message.append("- "+set.getString("comando")).append("\r");
                    }
                }
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }
            gameClient.getHabbo().alert(new String[]{message.toString()});
        }
        else if(opcao.equals("bloquear") || opcao.equals("block"))  {
            if (strings.length < 3) {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_loteria.error"));
                return true;
            }

            String comando = CommandHandler.getCommand(strings[2]).permission;

            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("INSERT INTO `phbplugin_roomblockcmd` (`room_id`, `comando`, `timestamp`, `user`) VALUES (?, ?, ?, ?);")) {
                statement.setInt(1, gameClient.getHabbo().getHabboInfo().getCurrentRoom().getId());
                statement.setString(2, comando);
                statement.setString(3, Emulator.getUnixTimestamp());
                statement.setInt(4, gameClient.getHabbo().getHabboInfo().getId());
                statement.execute();
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_blockcmd.blocked").replace("%command%", comando));
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }
        }
        else if(opcao.equals("desbloquear") || opcao.equals("unblock")) {
            if (strings.length < 3) {
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_blockcmd.error"));
                return true;
            }
            String comando = strings[2];
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement statement = connection.prepareStatement("DELETE FROM `phbplugin_roomblockcmd` WHERE room_id = ? AND comando = ?")) {
                statement.setInt(1, gameClient.getHabbo().getHabboInfo().getCurrentRoom().getId());
                statement.setString(2, comando);
                statement.execute();
                gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_blockcmd.unlocked").replace("%command%", comando));
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }
        } else {
            gameClient.getHabbo().whisper(Emulator.getTexts().getValue("commands.text.cmd_blockcmd.error"));
            return true;
        }
        return true;
    }
}