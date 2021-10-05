package com.eu.habbo.phbprefix;

import com.eu.habbo.Emulator;
import com.eu.habbo.habbohotel.users.Habbo;
import com.eu.habbo.messages.ServerMessage;
import com.eu.habbo.phbprefix.eventloader.LoadConfig;
import com.eu.habbo.phbprefix.eventloader.LoadPlayerCommands;
import com.eu.habbo.phbprefix.eventloader.LoadTexts;
import com.eu.habbo.plugin.EventHandler;
import com.eu.habbo.plugin.EventListener;
import com.eu.habbo.plugin.HabboPlugin;
import com.eu.habbo.plugin.events.emulator.EmulatorLoadedEvent;
import com.eu.habbo.plugin.events.users.UserLoginEvent;
import com.eu.habbo.plugin.events.users.UserTalkEvent;
import com.eu.habbo.plugin.events.users.UsernameTalkEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static com.eu.habbo.phbprefix.eventloader.LoadPermissions.checkDatabase;
import static com.eu.habbo.phbprefix.eventloader.PluginDatabaseRegister.checkPluginDB;

public class Main extends HabboPlugin implements EventListener {
    public static Main INSTANCE = null;
    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    @Override
    public void onEnable() {
        INSTANCE = this;
        Emulator.getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public static void onEmulatorLoaded(EmulatorLoadedEvent event) throws Exception {
        checkDatabase();
        checkPluginDB();
        LoadPlayerCommands.loadPlayerCommands();
        LoadTexts.loadTexts();
        LoadConfig.loadConfig();
        LOGGER.info("[PHBPrefixSystem] - Started!");
    }

    @Override
    public void onDisable() throws Exception {

    }

    @Override
    public boolean hasPermission(Habbo habbo, String s) {
        return false;
    }

    @EventHandler
    public static void UserTalkEvent(UserTalkEvent event) {
        if (Emulator.getConfig().getInt("phbprefix.textcolor.enabled") == 1)
            if (!event.chatMessage.getMessage().startsWith(":")) {
                if (event.chatType != event.chatType.WHISPER) {
                    if (!event.habbo.getHabboStats().cache.get("text_color").equals("black") && !event.habbo.getHabboStats().cache.get("text_color").equals("off"))
                        event.chatMessage.setMessage("@" + event.habbo.getHabboStats().cache.get("text_color") + "@" + event.chatMessage.getMessage());
                }
            }
    }

    @EventHandler
    public static void onUserLoginEvent(UserLoginEvent event) {
        try (Connection connection = Emulator.getDatabase().getDataSource().getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT prefix, prefix_color, name_color, text_color FROM users WHERE id = ?")) {
            statement.setInt(1, event.habbo.getHabboInfo().getId());
            try (ResultSet set = statement.executeQuery()) {
                if (set.next()) {
                    event.habbo.getHabboStats().cache.put("prefix", set.getString("prefix"));
                    event.habbo.getHabboStats().cache.put("prefix_color", set.getString("prefix_color"));
                    event.habbo.getHabboStats().cache.put("name_color", set.getString("name_color"));
                    event.habbo.getHabboStats().cache.put("text_color", set.getString("text_color"));
                }
            }
        } catch (SQLException e) {
            LOGGER.error(e.getMessage());
        }
    }

    @EventHandler
    public static void usernameTalkEvent(final UsernameTalkEvent event) throws Exception {
        final ServerMessage prefixMessage = new RoomUserNameChangedComposerPlugin(event.habbo, true).compose();
        event.setCustomComposer(prefixMessage);
    }

    public static String obterNick(final Habbo habbo, final boolean prefixo) {

        if (!prefixo) {
            return habbo.getHabboInfo().getUsername();
        }

        String Prefixo = habbo.getHabboStats().cache.get("prefix").toString();
        String CorNome = habbo.getHabboStats().cache.get("name_color").toString();
        String CorPrefixo = habbo.getHabboStats().cache.get("prefix_color").toString();
        String PrefixoFinal = "";
        String Username = habbo.getHabboInfo().getUsername();

        if (Prefixo == null)
            Prefixo = "";
        if (CorNome == null)
            CorNome = "";
        if (CorPrefixo == null)
            CorPrefixo = "";

        /// Prefixo
        if (!Prefixo.equals("off")) {
            if (CorPrefixo.equals("off")) {
                PrefixoFinal = "[" + Prefixo + "] ";
            } else if (CorPrefixo.contains("rainbow")) {
                String newPrefixo = "";
                for (int i = 0; i < Prefixo.length(); i++) {
                    newPrefixo += "<font color='" + gerarCorAleatoria() + "'>" + Prefixo.charAt(i) + "</font>";
                }
                PrefixoFinal = "<font color='" + gerarCorAleatoria() + "'>[" + newPrefixo + "]</font> ";
            } else if (CorPrefixo.equals("random")) {
                PrefixoFinal = "<font color='" + gerarCorAleatoria() + "'>[" + Prefixo + "]</font> ";
            } else {
                PrefixoFinal = "<font color='" + CorPrefixo + "'>[" + Prefixo + "]</font> ";
            }
        }

        /// Cores de nome
        if (CorNome.contains("rainbow")) {
            String newUsername = "";
            for (int i = 0; i < Username.length(); i++) {
                newUsername += "<font color='" + gerarCorAleatoria() + "'>" + Username.charAt(i) + "</font>";
            }
            Username = newUsername;
        } else if (CorNome.equals("random")) {
            Username = "<font color='" + gerarCorAleatoria() + "'>" + Username + "</font>";
        } else if (CorNome.equals("off")) {
        } else {
            Username = "<font color='" + CorNome + "'>" + Username + "</font>";
        }

        return PrefixoFinal + Username;

    }

    private static String gerarCorAleatoria() {
        String[] cores = {"#ff0000", "#ffa500", "#ffff00", "#008000", "#0000ff", "#4b0082", "#ee82ee", "#0ec6c9", "#e3eb0e", "#ac0eeb", "#ac0eeb", "#0c8996"};
        int randomIndex = (int) (Math.random() * cores.length);
        return cores[randomIndex];
    }

    public static void main(String[] args) {
        System.out.println("Don't run this separately");
    }
}