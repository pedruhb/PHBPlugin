package com.eu.habbo.phbplugin.utils;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.lang.reflect.Field;
import com.eu.habbo.habbohotel.permissions.PermissionsManager;
import com.eu.habbo.habbohotel.users.Habbo;
import java.sql.SQLException;
import com.eu.habbo.habbohotel.permissions.Rank;
import gnu.trove.map.hash.TIntObjectHashMap;
import com.eu.habbo.Emulator;

public class RespectThread implements Runnable
{
    private static final int DELAY = 10000;
    private static int LAST_DAILY_REFILL;
    
    public RespectThread() {
        Emulator.getThreading().run((Runnable)this, 0L);
    }
    
    @Override
    public void run() {
        Emulator.getThreading().run((Runnable)this, 10000L);
        final int time = Emulator.getIntUnixTimestamp();
        if (time - RespectThread.LAST_DAILY_REFILL > 86400) {
            this.refillDailyRespects();
            RespectThread.LAST_DAILY_REFILL = time;
        }
    }
    
    public void refillDailyRespects() {
        TIntObjectHashMap<Rank> ranks = null;
        try {
            final PermissionsManager permissionsManager = Emulator.getGameEnvironment().getPermissionsManager();
            final Field f = permissionsManager.getClass().getDeclaredField("ranks");
            f.setAccessible(true);
            final TIntObjectHashMap<Rank> allRanks = ranks = (TIntObjectHashMap<Rank>)f.get(permissionsManager);
        }
        catch (Exception ex) {}
        if (ranks != null) {
            for (final Rank rank : ranks.valueCollection()) {
                try (final Connection connection = Emulator.getDatabase().getDataSource().getConnection();
                     final PreparedStatement statement = connection.prepareStatement("UPDATE `users_settings` SET `daily_respect_points` = ?, `daily_pet_respect_points` = ? WHERE `user_id` IN (SELECT `id` FROM `users` WHERE `rank` = '" + rank.getId() + "')")) {
                    statement.setInt(1, Integer.parseInt((String)rank.getVariables().get((Object)"respects")));
                    statement.setInt(2, Integer.parseInt((String)rank.getVariables().get((Object)"respectspet")));
                    statement.executeUpdate();
                }
                catch (SQLException e) {
                    Emulator.getLogging().logSQLException(e);
                }
            }
        }
        if (Emulator.isReady) {
            for (final Habbo habbo : Emulator.getGameEnvironment().getHabboManager().getOnlineHabbos().values()) {
                habbo.getHabboStats().petRespectPointsToGive = Integer.parseInt((String)habbo.getHabboInfo().getRank().getVariables().get((Object)"respects"));
                habbo.getHabboStats().respectPointsToGive = Integer.parseInt((String)habbo.getHabboInfo().getRank().getVariables().get((Object)"respectspet"));
            }
        }
    }
    
    static {
        RespectThread.LAST_DAILY_REFILL = 0;
    }
}