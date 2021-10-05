package com.eu.habbo.phbprefix.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbprefix.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class LoadPermissions {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void checkDatabase() {
        LOGGER.info("[PHBPrefixSystem] - Loading Permissions...");
        boolean reloadPermissions = false;
        reloadPermissions = registerPermission("cmd_prefix", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_prefixcolor", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_namecolor", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_textcolor", "'0', '1', '2'", "1", reloadPermissions);
        if (reloadPermissions) {
            Emulator.getGameEnvironment().getPermissionsManager().reload();
        }
    }

    private static boolean registerPermission(String name, String options, String defaultValue, boolean defaultReturn) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE  `permissions` ADD  `" + name + "` ENUM(  " + options + " ) NOT NULL DEFAULT  '" + defaultValue + "'")) {
                statement.execute();
                return true;
            }
        } catch (SQLException e) {
        }
        return defaultReturn;
    }

}
