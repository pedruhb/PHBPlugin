package com.eu.habbo.phblotto.eventloader;

import com.eu.habbo.Emulator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class PluginDatabaseRegister {

    private static final Logger LOGGER = LoggerFactory.getLogger(PluginDatabaseRegister.class);

    public static void checkPluginDB() {
        CriarTabelaloteria();
    }

    private static boolean CriarTabelaloteria() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `users_loteria` (`id` INT(11) NOT NULL AUTO_INCREMENT,`user_id` INT(11) NULL DEFAULT NULL,`timestamp` INT(11) NULL DEFAULT NULL,PRIMARY KEY (`id`) USING BTREE) COMMENT='PHB PLUGIN'COLLATE='latin1_swedish_ci' ENGINE=InnoDB AUTO_INCREMENT=0;")) {
                statement.execute();
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }
}