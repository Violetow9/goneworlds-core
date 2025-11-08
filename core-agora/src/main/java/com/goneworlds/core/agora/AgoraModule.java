package com.goneworlds.core.agora;

import com.goneworlds.core.agora.chat.AgoraChatModule;
import com.goneworlds.core.agora.global.GlobalPlayerCountModule;
import com.goneworlds.core.agora.hero.HeroModule;
import com.goneworlds.core.agora.heroselection.HeroSelectionModule;
import com.goneworlds.core.agora.lobbyselector.LobbySelectorModule;
import com.goneworlds.core.agora.matchfound.MatchFoundModule;
import com.goneworlds.core.agora.player.LobbyPlayerModule;
import com.goneworlds.core.agora.queue.QueueModule;
import com.goneworlds.core.agora.rabbit.LobbyRabbitModule;
import com.goneworlds.core.agora.scoreboard.LobbyScoreboardModule;
import com.goneworlds.core.agora.server.LobbyServerModule;
import com.goneworlds.core.bukkit.CoreBukkitModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class AgoraModule extends AbstractModule {
    private final Plugin plugin;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreBukkitModule(this.plugin));

        // Common implementations modules
        install(new LobbyRabbitModule());

        // Lobby modules
        install(new LobbyServerModule());
        install(new LobbyPlayerModule());
        install(new QueueModule());
        install(new LobbySelectorModule());
        install(new HeroModule());
        install(new MatchFoundModule());
        install(new LobbyScoreboardModule());
        install(new AgoraChatModule());
        install(new HeroSelectionModule());
        install(new GlobalPlayerCountModule());
    }

    @Provides
    @Singleton
    @LobbyName
    public String provideLobbyName() {
        return System.getenv("LOBBY_NAME");
    }
}
