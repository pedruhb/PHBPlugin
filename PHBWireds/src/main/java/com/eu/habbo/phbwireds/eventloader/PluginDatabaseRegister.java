package com.eu.habbo.phbwireds.eventloader;

import com.eu.habbo.Emulator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PluginDatabaseRegister {

    private static final Logger LOGGER = LoggerFactory.getLogger(PluginDatabaseRegister.class);

    public static void checkPluginDB() {
        CriarTabelaWiredLogs();
        CriarTabelaWiredDiamante();
        CriarTabelaWiredPontos();
    }

    private static boolean CriarTabelaWiredLogs() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_wired_logs` (`id` INT(11) NOT NULL AUTO_INCREMENT,`user_id` INT(11) NULL DEFAULT NULL,`room_id` INT(11) NULL DEFAULT NULL,`amount` INT(11) NULL DEFAULT NULL,`type` INT(11) NULL DEFAULT NULL,`timestamp` INT(11) NULL DEFAULT NULL,INDEX `id` (`id`) USING BTREE) COLLATE='latin1_swedish_ci' ENGINE=InnoDB;")) {
                statement.execute();
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaWiredDiamante() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_wired_diamonds_onetime` ( `id` INT NULL AUTO_INCREMENT, `wired_id` INT NULL, `user_id` INT NULL, `room_id` INT NULL, INDEX `id` (`id`)) COLLATE='latin1_swedish_ci';")) {
                statement.execute();
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaWiredPontos() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_wired_pontos` (`id` INT NOT NULL AUTO_INCREMENT,`user_id` INT NULL,`room_id` INT NULL,`timestamp` INT NULL,PRIMARY KEY (`id`)) COLLATE='latin1_swedish_ci';")) {
                statement.execute();
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

}