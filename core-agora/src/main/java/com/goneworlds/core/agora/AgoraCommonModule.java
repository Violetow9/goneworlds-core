package com.goneworlds.core.agora;

import com.goneworlds.core.agora.chat.ChatCommonModule;
import com.goneworlds.core.agora.global.GlobalPlayerCountCommonModule;
import com.goneworlds.core.agora.hero.HeroCommonModule;
import com.goneworlds.core.agora.lobbyselector.LobbySelectorCommonModule;
import com.goneworlds.core.agora.match.MatchCommonModule;
import com.goneworlds.core.agora.player.LobbyPlayerCommonModule;
import com.goneworlds.core.agora.queue.QueueCommonModule;
import com.goneworlds.core.agora.scoreboard.LobbyScoreboardModule;
import com.goneworlds.core.bukkit.CoreBukkitCommonModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class AgoraCommonModule extends AbstractModule {
    private final Plugin plugin;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreBukkitCommonModule(this.plugin));

        // Lobby modules
        install(new LobbyPlayerCommonModule());
        install(new QueueCommonModule());
        install(new LobbySelectorCommonModule());
        install(new HeroCommonModule());
        install(new MatchCommonModule());
        install(new LobbyScoreboardModule());
        install(new ChatCommonModule());
        install(new GlobalPlayerCountCommonModule());
    }

    @Provides
    @Singleton
    @LobbyName
    public String provideLobbyName() {
        return System.getenv("LOBBY_NAME");
    }
}
