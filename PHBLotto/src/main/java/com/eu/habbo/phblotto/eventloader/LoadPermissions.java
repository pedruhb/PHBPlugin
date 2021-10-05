package com.eu.habbo.phblotto.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phblotto.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class LoadPermissions {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void checkDatabase() {

        boolean reloadPermissions = false;
        reloadPermissions = registerPermission("cmd_buylotto", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_lotto", "'0', '1'", "0", reloadPermissions);


        if (reloadPermissions)
        {
            Emulator.getGameEnvironment().getPermissionsManager().reload();
        }
    }

    private static boolean registerPermission(String name, String options, String defaultValue, boolean defaultReturn)
    {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection())
        {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE  `permissions` ADD  `" + name +"` ENUM(  " + options + " ) NOT NULL DEFAULT  '" + defaultValue + "'"))
            {
                statement.execute();
                return true;
            }
        }
        catch (SQLException e)
        {}
        return defaultReturn;
    }

}
