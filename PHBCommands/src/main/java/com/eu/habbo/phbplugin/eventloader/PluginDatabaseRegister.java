package com.eu.habbo.phbplugin.eventloader;

import com.eu.habbo.Emulator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class PluginDatabaseRegister {

    private static final Logger LOGGER = LoggerFactory.getLogger(PluginDatabaseRegister.class);

    public static void checkPluginDB() {
        LOGGER.info("[PHBCommands] - Loading database...");

        //// Permissions
        registerPermissionInt("respects", 3);
        registerPermissionInt("respectspet", 3);
        registerPermissionInt("premiar_moedas", 100);
        registerPermissionInt("premiar_duckets", 100);
        registerPermissionInt("premiar_diamantes", 10);
        registerPermissionInt("premiar_gotw", 0);
        registerPermissionInt("premiar_conquistas", 3);
        registerPermissionInt("promo_conquistas", 3);

        //// Users
        registerUserInt("game_level", 0);
        registerUserInt("game_total_level", 0);
        registerUserInt("promo_level", 0);
        registerUser("loginstaff_pin", "123");

        /// Rooms
        registerRoomInt("phbplugin_cooldown", 0);

        /// Criar tabelas
        CriarTabelaPayLogs();
        CriarTabelaRoomBlockCMD();
    }

    private static boolean registerPermissionInt(String name, Integer defaultValue) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE `permissions` ADD COLUMN `" + name + "` INT NOT NULL DEFAULT '" + defaultValue + "';")) {
                statement.execute();
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean registerRoomInt(String name, Integer defaultValue) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE `rooms` ADD COLUMN `" + name + "` INT NOT NULL DEFAULT '" + defaultValue + "';")) {
                statement.execute();
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }


    private static boolean registerUserInt(String name, Integer defaultValue) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE `users` ADD COLUMN `" + name + "` INT NOT NULL DEFAULT '" + defaultValue + "';")) {
                statement.execute();
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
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

    private static boolean registerUserEnum(String name, String options, String defaultValue) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE  `users` ADD  `" + name + "` ENUM(  " + options + " ) NOT NULL DEFAULT  '" + defaultValue + "'")) {
                statement.execute();
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaPayLogs() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_paylogs` (`id` INT(11) NOT NULL AUTO_INCREMENT,`user_envia` INT(11) NOT NULL DEFAULT '0',`user_recebe` INT(11) NOT NULL DEFAULT '0',`valor` INT(11) NOT NULL DEFAULT '0',`currency` INT(11) NOT NULL DEFAULT '0',`time` INT(11) NOT NULL DEFAULT '0',PRIMARY KEY (`id`) USING BTREE)COLLATE='latin1_swedish_ci'ENGINE=InnoDB;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_paylogs'...");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaRoomBlockCMD() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_roomblockcmd` (`id` INT(11) NOT NULL AUTO_INCREMENT,`room_id` INT(11) NULL DEFAULT NULL,`comando` VARCHAR(100) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',`timestamp` INT(11) NULL DEFAULT NULL,`user` INT(11) NULL DEFAULT NULL,PRIMARY KEY (`id`) USING BTREE)COLLATE='latin1_swedish_ci'ENGINE=InnoDB;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_roomblockcmd'...");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

}