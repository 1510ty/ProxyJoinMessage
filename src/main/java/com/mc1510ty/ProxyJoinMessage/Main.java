package com.mc1510ty.ProxyJoinMessage;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.event.connection.PostLoginEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

@Plugin(id = "proxyjoinmessage", name = "ProxyJoinMessage", version = "1.0.0", authors = {"1510ty"})
public class Main {

    private final ProxyServer server;

    @Inject
    public Main(ProxyServer server) {
        this.server = server;
    }

    @Subscribe
    public void onJoin(PostLoginEvent event) {
        Player player = event.getPlayer();
        server.sendMessage(Component.text(player.getUsername() + "がサーバーに参加しました",NamedTextColor.AQUA));
    }

    @Subscribe
    public void onQuit(DisconnectEvent event) {
        Player player = event.getPlayer();
        server.sendMessage(Component.text(player.getUsername() + "がサーバーから退出しました",NamedTextColor.AQUA));
    }

}
