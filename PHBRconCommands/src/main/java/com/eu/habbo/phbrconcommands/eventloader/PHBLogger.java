package com.eu.habbo.phbrconcommands.eventloader;

import com.eu.habbo.Emulator;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class PHBLogger {

    public static void WiredCreditsLog(Integer userId, Integer amount, Integer pointId, Integer roomId) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement pstmt = connection.prepareStatement("INSERT INTO `phbplugin_wired_logs` (`user_id`, `room_id`, `amount`, `type`, `timestamp`) VALUES (?, ?, ?, ?, ?);", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, roomId);
            pstmt.setInt(3, amount);
            pstmt.setInt(4, pointId);
            pstmt.setInt(5, Emulator.getIntUnixTimestamp());
            pstmt.execute();
        } catch (SQLException e) {
            Emulator.getLogging().logSQLException(e);
        }
    }

}
