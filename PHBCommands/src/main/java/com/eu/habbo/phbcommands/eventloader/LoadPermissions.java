package com.eu.habbo.phbcommands.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbcommands.Main;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class LoadPermissions {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void checkDatabase() {
        LOGGER.info("[PHBCommands] - Loading permissions...");
        boolean reloadPermissions = false;
        reloadPermissions = registerPermission("cmd_afk", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_blockcmd", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_builder", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_buyroom", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_cataltd", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_roomowner", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_closedice", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_closeroom", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_dj", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_emptyphb", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_flaguser", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_randomuser", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_roomrandomuser", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_giveachievement", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_givecredits", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_givepoints", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_goto", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_hit", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_invisiblephb", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_layphb", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_loginstaff", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_openroom", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_pay", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_rankalert", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_reward", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_rewardpromo", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_rolldice", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_sellroom", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_roompublic", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_online", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_sit", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_staffson", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_superpull", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_superpush", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_tproom", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_tptome", "'0', '1', '2'", "2", reloadPermissions);
        reloadPermissions = registerPermission("cmd_tie", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_update_catalog_phb", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_userson", "'0', '1', '2'", "1", reloadPermissions);
        reloadPermissions = registerPermission("cmd_viewfakes", "'0', '1', '2'", "0", reloadPermissions);
        reloadPermissions = registerPermission("cmd_whereisit", "'0', '1', '2'", "1", reloadPermissions);


        reloadPermissions = registerPermission("acc_override_blockcmd", "'0', '1'", "0", reloadPermissions);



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
