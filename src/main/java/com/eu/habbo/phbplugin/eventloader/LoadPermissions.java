package com.eu.habbo.phbplugin.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbplugin.PHBPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class LoadPermissions {

    private static final Logger LOGGER = LoggerFactory.getLogger(PHBPlugin.class);

    public static void checkDatabase() {
        LOGGER.info("[PHB Plugin] - Carregando permissoes...");
        boolean reloadPermissions = false;
        reloadPermissions = registerPermission("cmd_slime", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_hug", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_nuke", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_afk", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_tptome", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_superpull", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_superpush", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_eventalert", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_mencionar", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_premiar", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_roomvideo", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_sexo", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_abrirquarto", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_fecharquarto", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_prefixo", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_prefixocor", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_nomecor", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_loteriacomprar", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_loteria", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_hotelvideo", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_eventosoff", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_cataltd", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_givecredits", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_givepoints", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_roompublic", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_emptyphb", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_furnidata", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_amarrar", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_bater", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_ondeta", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_disablesex", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("acc_hotel_alertltdbuy", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("acc_removermobis", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_hotelimage", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_roomimage", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_coloradd", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_cortexto", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_bemvindo", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_sellroom", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_buyroom", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_viewfakes", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_dj", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_editaritem", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_layphb", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_tproom", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_mudardono", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_emoji", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_rolldice", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_closedice", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("acc_closedice_room", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_pay", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_staffson", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_userson", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_rankalert", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_inv", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_flaguser", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_builder", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_invisiblephb", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("acc_override_blockcmd", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_blockcmd", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("acc_override_sex", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_update_catalog_phb", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_nitro", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_youtube", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_roomcooldown", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("acc_override_roomcooldown", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_pontopromo", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_giveachievement", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_roomrandomuser", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_randomuser", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("acc_delete_any_room", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_onlines", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_addvideo", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_gerenciartv", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("acc_mencao_everyone", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("acc_mencao_staff", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("acc_mencao_room", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("acc_mencao_friends", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("acc_mencao_user", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_youtubemusic", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_roomiframe", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_loginstaff", "'0', '1'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_beijar", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_goto", "'0', '1'", "1", reloadPermissions);
        reloadPermissions = registerPermission("acc_command_logger", "'0', '1'", "0", reloadPermissions);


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
                LOGGER.info("[PHB Plugin] - Adicionando a permissao \"" + name +"\"!");
                return true;
            }
        }
        catch (SQLException e)
        {}

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection())
        {
            try (PreparedStatement statement = connection.prepareStatement("ALTER TABLE  `rooms` ADD  `" + "is_forsale" +"` ENUM(  " + options + " ) NOT NULL DEFAULT  '" + "0" + "'"))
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
