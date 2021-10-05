package com.eu.habbo.phbprefix.eventloader;

import com.eu.habbo.Emulator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class PluginDatabaseRegister {

    private static final Logger LOGGER = LoggerFactory.getLogger(PluginDatabaseRegister.class);

    public static void checkPluginDB() {
        LOGGER.info("[PHBPrefixSystem] - Loading database...");
        registerUser("prefix", "off");
        registerUser("prefix_color", "");
        registerUser("name_color", "");
        registerUser("text_color", "black");
    }

    private static boolean registerUser(String name, String defaultValue) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE `users` ADD COLUMN `" + name + "` VARCHAR(110) NULL DEFAULT '" + defaultValue + "';")) {
                statement.execute();
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

}