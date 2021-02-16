package com.eu.habbo.phbplugin.eventloader;

import com.eu.habbo.Emulator;
import com.eu.habbo.phbplugin.PHBPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoadConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(PHBPlugin.class);

    public static void loadConfig() {
        try {
            LOGGER.info("[PHB Plugin] - Carregando configuracoes do emulador...");

            Emulator.getConfig().register("fun.cmd_hug.enable", "9");

            Emulator.getConfig().register("commands.option.cmd_loteria.contar", "contar");
            Emulator.getConfig().register("commands.option.cmd_loteria.premiar", "premiar");
            Emulator.getConfig().register("commands.option.cmd_loteria.lista", "lista");

            Emulator.getConfig().register("commands.option.loteria_valor_diamantes", "900");

            Emulator.getConfig().register("commands.cmd_premiar.badge.prefix", "NVLL");
            Emulator.getConfig().register("commands.cmd_premiar.badge.max", "100");

            Emulator.getConfig().register("interaction.arca.seasonal.id", "103");

            Emulator.getConfig().register("commands.afk.enable", "517");

            /// Cooldown
            Emulator.getConfig().register("commands.cooldown.minrank", "16");
            Emulator.getConfig().register("commands.cooldown.time.bater", "100");
            Emulator.getConfig().register("commands.cooldown.time.beijar", "100");
            Emulator.getConfig().register("commands.cooldown.time.sexo", "200");
            Emulator.getConfig().register("commands.cooldown.time.nuke", "100");
            Emulator.getConfig().register("commands.cooldown.time.hug", "100");
            Emulator.getConfig().register("commands.cooldown.time.slime", "100");
            Emulator.getConfig().register("commands.cooldown.time.puxar", "5");
            Emulator.getConfig().register("commands.cooldown.time.empurrar", "5");

            Emulator.getConfig().register("commands.coloradd.imagelink", "https://i.imgur.com/8XdXPZ8.png");


        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
