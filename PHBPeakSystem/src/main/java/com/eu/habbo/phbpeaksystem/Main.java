package com.eu.habbo.phbpeaksystem;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.eu.habbo.plugin.events.users.UserLoginEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public Integer UsersPeak = 0;
    public Integer UsersPeakLastInsert = 0;
    public String PeakDate = new SimpleDateFormat("yyyy/MM/dd").format(Calendar.getInstance().getTime());
    public Integer MaxUsersOn = 0;

    @Override
    public void onEnable() {
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(this, this);
    }

    @Override
    public void onDisable() throws Exception {

    }

    @Override
    public boolean hasPermission(Habbo habbo, String s) {
        return false;
    }

    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws Exception {

        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection()) {
            try (PreparedStatement statement = connection.prepareStatement("CREATE TABLE `graficos_phbplugin` (`id` INT(11) NOT NULL AUTO_INCREMENT,`onlines` INT(11) NULL DEFAULT NULL,`timestamp` INT(11) NULL DEFAULT NULL,PRIMARY KEY (`id`) USING BTREE,UNIQUE INDEX `timestamp` (`timestamp`) USING BTREE) COLLATE='latin1_swedish_ci' ENGINE=InnoDB ROW_FORMAT=COMPACT AUTO_INCREMENT=0;")) {
                statement.execute();
            }
        } catch (SQLException e) {
        }

        Emulator.getConfig().register("phbplugin.peak.time.seconds", "10");

        LOGGER.info("[PHBPeakSystem] Started!   Function time -> "+Emulator.getConfig().getInt("phbplugin.peak.time.seconds", 10));

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                Main.Peak();
            }
        }, 0, Emulator.getConfig().getInt("phbplugin.peak.time.seconds", 10) * 1000);
    }

    public static void Peak() {
        if (INSTANCE.UsersPeakLastInsert != INSTANCE.UsersPeak) {
            try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                 PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `graficos_phbplugin` (`onlines`, `timestamp`) VALUES (?,?);", Statement.RETURN_GENERATED_KEYS)) {
                pstmt.setInt(1, INSTANCE.UsersPeak);
                pstmt.setInt(2, Emulator.getIntUnixTimestamp());
                pstmt.execute();
                INSTANCE.UsersPeakLastInsert = INSTANCE.UsersPeak;
            } catch (SQLException e) {
                Emulator.getLogging().logSQLException(e);
            }
        }
    }

    @EventHandler
    public static void onUserLoginEvent(UserLoginEvent event) {

        /// zera o peak se mudar de dia
        if (INSTANCE.PeakDate != new SimpleDateFormat("yyyy/MM/dd").format(Calendar.getInstance().getTime())) {
            INSTANCE.UsersPeak = 0;
            INSTANCE.PeakDate = new SimpleDateFormat("yyyy/MM/dd").format(Calendar.getInstance().getTime());
        }

        /// Verifica se o valor do peak é maior que a quantidade de users online atualmente
        if (Emulator.getGameEnvironment().getHabboManager().getOnlineCount() > INSTANCE.UsersPeak) {
            INSTANCE.UsersPeak = Emulator.getGameEnvironment().getHabboManager().getOnlineCount();
        }

        if (Emulator.getGameEnvironment().getHabboManager().getOnlineCount() > INSTANCE.MaxUsersOn)
            INSTANCE.MaxUsersOn = Emulator.getGameEnvironment().getHabboManager().getOnlineCount();

    }

    public static void main(String[] args) {
        System.out.println("Don't run this separately");
    }
}