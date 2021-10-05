package com.eu.habbo.phbcommands.eventloader;

public class loadAll {
    public static void loadAll() {
        LoadPlayerCommands.loadPlayerCommands();
        LoadTexts.loadTexts();
        LoadConfig.loadConfig();
    }
}
