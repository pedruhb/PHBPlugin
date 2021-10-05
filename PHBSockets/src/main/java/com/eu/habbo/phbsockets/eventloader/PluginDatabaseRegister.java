package com.eu.habbo.phbsockets.eventloader;

import com.eu.habbo.Emulator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class PluginDatabaseRegister {

    private static final Logger LOGGER = LoggerFactory.getLogger(PluginDatabaseRegister.class);

    public static void checkPluginDB() {
        LOGGER.info("[PHB Plugin] - Carregando campos do banco de dados...");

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
        registerUser("prefixo", "off");
        registerUser("prefixo_cor", "");
        registerUser("nome_cor", "");
        registerUser("texto_cor", "black");
        registerUserEnum("event_alert", "'true', 'false'", "true");
        registerUserEnum("sex_enabled", "'true', 'false'", "true");
        registerUserEnum("nitro_enabled", "'true', 'false'", "false");
        registerUser("loginstaff_pin", "123");

        /// Rooms
        registerRoomInt("phbplugin_cooldown", 0);

        /// Criar tabelas
        CriarTabelaGraficos();
        CriarTabelaPHBCommandLogs();
        CriarTabelaArcas();
        CriarTabelaPegarMobisLogs();
        CriarTabelaWiredDarMobi();
        CriarTabelaMarketplaceLogs();
        CriarTabelaPayLogs();
        CriarTabelaRoomBlockCMD();
        CriarTabelaYoutubeTv();
        CriarTabelaloteria();
        CriarTabelaRedeemLogs();
        CriarTabelaWiredLogs();
        CriarTabelaWiredDiamante();
        CriarTabelaWiredPontos();
    }

    private static boolean registerPermissionInt(String name, Integer defaultValue) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE `permissions` ADD COLUMN `" + name + "` INT NOT NULL DEFAULT '" + defaultValue + "';")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Adicionando campo int \"" + name + "\" na tabela permissions!");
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
                LOGGER.info("[PHB Plugin] - Adicionando campo int \"" + name + "\" na tabela rooms!");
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
                LOGGER.info("[PHB Plugin] - Adicionando campo int \"" + name + "\" na tabela users!");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean registerUser(String name, String defaultValue) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE `users` ADD COLUMN `"+name+"` VARCHAR(110) NULL DEFAULT '"+defaultValue+"';")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Adicionando campo \"" + name + "\" na tabela users!");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean registerUserEnum(String name, String options, String defaultValue)
    {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection())
        {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE  `users` ADD  `" + name +"` ENUM(  " + options + " ) NOT NULL DEFAULT  '" + defaultValue + "'"))
            {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Adicionando campo enum \"" + name +"\" na tabela users!");
                return true;
            }
        }
        catch (SQLException e)
        {}
        return false;
    }

    private static boolean CriarTabelaGraficos() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `graficos_phbplugin` (`id` INT(11) NOT NULL AUTO_INCREMENT,`onlines` INT(11) NULL DEFAULT NULL,`timestamp` INT(11) NULL DEFAULT NULL,PRIMARY KEY (`id`) USING BTREE,UNIQUE INDEX `timestamp` (`timestamp`) USING BTREE) COLLATE='latin1_swedish_ci' ENGINE=InnoDB ROW_FORMAT=COMPACT AUTO_INCREMENT=0;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'graficos_phbplugin'...");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaPHBCommandLogs() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbcommandlogs` (`user_id` INT(11) NOT NULL,`room_id` INT(11) NOT NULL,`timestamp` INT(11) NOT NULL,`command` VARCHAR(256) NOT NULL DEFAULT '' COLLATE 'latin1_swedish_ci',`params` VARCHAR(256) NOT NULL DEFAULT '' COLLATE 'latin1_swedish_ci',`succes` ENUM('no','yes') NOT NULL DEFAULT 'yes' COLLATE 'latin1_swedish_ci',INDEX `user_id` (`user_id`) USING BTREE,INDEX `user_data` (`user_id`, `timestamp`) USING BTREE,INDEX `command` (`command`) USING BTREE)COLLATE='latin1_swedish_ci'ENGINE=MyISAM ROW_FORMAT=DYNAMIC;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbcommandlogs'...");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaArcas() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_arcas` (`id` INT(11) NOT NULL AUTO_INCREMENT,`item_id` INT(11) NOT NULL DEFAULT '0',`premio` INT(11) NOT NULL DEFAULT '0',`premio_tipo` ENUM('moedas','duckets','diamantes','gotw','item') NOT NULL DEFAULT 'moedas' COLLATE 'latin1_swedish_ci',PRIMARY KEY (`id`) USING BTREE)COLLATE='latin1_swedish_ci'ENGINE=InnoDB;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_arcas'...");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaMarketplaceLogs() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_marketplace_logs` (`id` INT(11) NOT NULL AUTO_INCREMENT,`item_id` INT(11) NULL DEFAULT NULL,`base_item_id` INT(11) NULL DEFAULT NULL,`vendedor` INT(11) NULL DEFAULT NULL,`comprador` INT(11) NULL DEFAULT NULL,`limited_sells` INT(11) NULL DEFAULT '0',`limited_stack` INT(11) NULL DEFAULT '0',`time` INT(11) NULL DEFAULT NULL,PRIMARY KEY (`id`) USING BTREE)COLLATE='latin1_swedish_ci'ENGINE=InnoDB AUTO_INCREMENT=0;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_marketplace_logs'...");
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

    private static boolean CriarTabelaPegarMobisLogs() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_pegarmobis_logs` (`id` INT(11) NOT NULL AUTO_INCREMENT,`user_id` INT(11) NULL DEFAULT NULL,`item_id` INT(11) NULL DEFAULT NULL,`dono_item_id` INT(11) NULL DEFAULT NULL,`quarto_id` INT(11) NULL DEFAULT NULL,`time` INT(11) NULL DEFAULT NULL,PRIMARY KEY (`id`) USING BTREE)COLLATE='latin1_swedish_ci'ENGINE=InnoDB;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_pegarmobis_logs'...");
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

    private static boolean CriarTabelaWiredDarMobi() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_wired_givefurni` (`id` INT(11) NOT NULL AUTO_INCREMENT,`user_id` INT(11) NOT NULL,`room_id` INT(11) NOT NULL,`item_id` INT(11) NOT NULL,`wired_id` INT(11) NOT NULL,`timestamp` VARCHAR(50) NOT NULL COLLATE 'latin1_swedish_ci',PRIMARY KEY (`id`) USING BTREE)COMMENT='Tabela responsável por salvar dados do Wired de dar mobis somente uma vez.'COLLATE='latin1_swedish_ci'ENGINE=InnoDB;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_wired_givefurni'...");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaYoutubeTv() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_youtubetv` (`id` INT(11) NOT NULL AUTO_INCREMENT,`user_id` INT(11) NULL DEFAULT NULL,`video_id` VARCHAR(100) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',`video_titulo` VARCHAR(150) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',`video_canal` VARCHAR(100) NULL DEFAULT NULL COLLATE 'latin1_swedish_ci',PRIMARY KEY (`id`) USING BTREE)COLLATE='latin1_swedish_ci'ENGINE=InnoDB AUTO_INCREMENT=0;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_youtubetv'...");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaloteria() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `users_loteria` (`id` INT(11) NOT NULL AUTO_INCREMENT,`user_id` INT(11) NULL DEFAULT NULL,`timestamp` INT(11) NULL DEFAULT NULL,PRIMARY KEY (`id`) USING BTREE) COMMENT='PHB PLUGIN'COLLATE='latin1_swedish_ci' ENGINE=InnoDB AUTO_INCREMENT=0;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'users_loteria'...");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaRedeemLogs() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_redeem_logs` (`id` INT(11) NOT NULL AUTO_INCREMENT,`user_id` INT(11) NULL DEFAULT NULL,`item_id` INT(11) NULL DEFAULT NULL,`base_item_id` INT(11) NULL DEFAULT NULL,`type` INT(11) NULL DEFAULT NULL,`amount` INT(11) NULL DEFAULT NULL,`date` INT(11) NULL DEFAULT NULL,INDEX `id` (`id`) USING BTREE) COLLATE='latin1_swedish_ci' ENGINE=InnoDB AUTO_INCREMENT=0;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_redeem_logs'...");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    private static boolean CriarTabelaWiredLogs() {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `phbplugin_wired_logs` (`id` INT(11) NOT NULL AUTO_INCREMENT,`user_id` INT(11) NULL DEFAULT NULL,`room_id` INT(11) NULL DEFAULT NULL,`amount` INT(11) NULL DEFAULT NULL,`type` INT(11) NULL DEFAULT NULL,`timestamp` INT(11) NULL DEFAULT NULL,INDEX `id` (`id`) USING BTREE) COLLATE='latin1_swedish_ci' ENGINE=InnoDB;")) {
                statement.execute();
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_wired_logs'...");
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
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_wired_diamonds_onetime'...");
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
                LOGGER.info("[PHB Plugin] - Criando tabela 'phbplugin_wired_pontos'...");
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }



}
