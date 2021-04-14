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
            Emulator.getConfig().register("commands.cmd_premiar.remove.old.badge", "0");
            Emulator.getConfig().register("commands.cmd_premiar.seasonal.id", "103");
            Emulator.getConfig().register("interaction.arca.seasonal.id", "103");
            Emulator.getConfig().register("commands.afk.enable", "517");
            Emulator.getConfig().register("commands.cooldown.minrank", "16");
            Emulator.getConfig().register("commands.cooldown.time.bater", "100");
            Emulator.getConfig().register("commands.cooldown.time.beijar", "100");
            Emulator.getConfig().register("commands.cooldown.time.sexo", "200");
            Emulator.getConfig().register("commands.cooldown.time.nuke", "100");
            Emulator.getConfig().register("commands.cooldown.time.hug", "100");
            Emulator.getConfig().register("commands.cooldown.time.slime", "100");
            Emulator.getConfig().register("commands.cooldown.time.puxar", "5");
            Emulator.getConfig().register("commands.cooldown.time.empurrar", "5");
            Emulator.getConfig().register("commands.cooldown.time.lay", "5");
            Emulator.getConfig().register("commands.cooldown.time.sit", "5");
            Emulator.getConfig().register("commands.coloradd.imagelink", "https://i.imgur.com/8XdXPZ8.png");
            Emulator.getConfig().register("phbplugin.mencao.staff.minrank", "10");
            Emulator.getConfig().register("phbplugin.mencao.everyone.minrank", "10");
            Emulator.getConfig().register("phbplugin.eventalert.fecharquarto.tempo", "12");
            Emulator.getConfig().register("phbplugin.eventalert.abrirquarto.enabled", "1");
            Emulator.getConfig().register("phbplugin.eventalert.fecharquarto.enabled", "1");
            Emulator.getConfig().register("phbplugin.habboair.alertaincompativel.enabled", "1");
            Emulator.getConfig().register("phbplugin.habboair.prefixsso", "SSO");
            Emulator.getConfig().register("phbplugin.comprasltd.alert.enabled", "1");
            Emulator.getConfig().register("phbplugin.peak.enabled", "1");
            Emulator.getConfig().register("phbplugin.peak.time", "5");
            Emulator.getConfig().register("phbplugin.items.botem.sun.effect", "548");
            Emulator.getConfig().register("phbplugin.items.botem.moon.effect", "531");
            Emulator.getConfig().register("phbplugin.items.botem.earth.snake.effect", "23");
            Emulator.getConfig().register("phbplugin.items.botem.earth.troll.effect", "26");
            Emulator.getConfig().register("phbplugin.wireds.seasonal.id", "103");
            Emulator.getConfig().register("phbplugin.rosie.bubble.image.url","${image.library.url}notifications/generic.png");
            Emulator.getConfig().register("phbplugin.rosie.buyroom.currency.type","5");
            Emulator.getConfig().register("phbplugin.command.not.found.error.enabled", "1");
            Emulator.getConfig().register("phbplugin.feiralivre.limite", "1000000000");
            Emulator.getConfig().register("ws.host", "0.0.0.0");
            Emulator.getConfig().register("ws.port", "8443");
            Emulator.getConfig().register("ws.cert.pass", "");
            Emulator.getConfig().register("phbplugin.command.emoji.user.url", "http://habbo.city/habbo-imaging/avatarimage?figure=%look%&headonly=1");
            Emulator.getConfig().register("phbplugin.command.emoji.url", "http://localhost/swf/c_images/phbplugin_emojis/%id%.png");
            Emulator.getConfig().register("phbplugin.command.emoji.limite", "189");
            Emulator.getConfig().register("phbplugin.command.emoji.tamanho", "24");
            Emulator.getConfig().register("phbplugin.command.emoji.lista", "habbopages/chat/emoji.txt");
            Emulator.getConfig().register("phbplugin.commands.staffons.minrank", "10");
            Emulator.getConfig().register("phbplugin.nomecor.enabled", "1");
            Emulator.getConfig().register("phbplugin.blockcmd.enabled", "1");
            Emulator.getConfig().register("phbplugin.feiralivre.somenteltd.enabled", "1");
            Emulator.getConfig().register("phbplugin.idlekick.roomowner.enabled", "1");
            Emulator.getConfig().register("phbplugin.idlekick.allusers.enabled", "1");
            Emulator.getConfig().register("phbplugin.wordfilter.alert.enabled", "1");
            Emulator.getConfig().register("phbplugin.wordfilter.alert.minrank", "10");
            Emulator.getConfig().register("phbplugin.cmd_amarrar.enable", "995");
            Emulator.getConfig().register("phbplugin.cmd_youtube.apikey", "");
            Emulator.getConfig().register("phbplugin.cmd_covid.api_url", "https://covid19-brazil-api.now.sh/api/report/v1/brazil");
            Emulator.getConfig().register("phbplugin.cmd_dj.image_url", "${image.library.url}notifications/fig/%look%.png");
            Emulator.getConfig().register("phbplugin.wired.showbubble.image_url", "${image.library.url}notifications/furni_placement_error.png");
            Emulator.getConfig().register("phbplugin.about.serverinfo.minrank", "10");
        } catch (Exception ex) {
            Emulator.getLogging().logErrorLine(ex);
        }
    }
}
