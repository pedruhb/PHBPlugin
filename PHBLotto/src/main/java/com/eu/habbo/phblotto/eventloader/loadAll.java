package com.eu.habbo.phblotto.eventloader;

public class loadAll {
    public static void loadAll(){
        LoadPlayerCommands.loadPlayerCommands();
        LoadTexts.loadTexts();
        LoadConfig.loadConfig();
    }
}
