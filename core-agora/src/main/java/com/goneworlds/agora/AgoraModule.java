package com.goneworlds.agora;

import com.goneworlds.agora.chat.AgoraChatModule;
import com.goneworlds.agora.global.GlobalPlayerCountModule;
import com.goneworlds.agora.hero.HeroModule;
import com.goneworlds.agora.heroselection.HeroSelectionModule;
import com.goneworlds.agora.lobbyselector.LobbySelectorModule;
import com.goneworlds.agora.matchfound.MatchFoundModule;
import com.goneworlds.agora.player.LobbyPlayerModule;
import com.goneworlds.agora.queue.QueueModule;
import com.goneworlds.agora.rabbit.LobbyRabbitModule;
import com.goneworlds.agora.scoreboard.LobbyScoreboardModule;
import com.goneworlds.agora.server.LobbyServerModule;
import com.goneworlds.agora.spawn.LobbySpawnModule;
import com.goneworlds.agora.tablist.TablistModule;
import com.goneworlds.core.bukkit.CoreBukkitModule;
import com.goneworlds.core.common.CoreEnvironment;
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
    private final CoreEnvironment environment;
    private final Plugin plugin;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreBukkitModule(this.environment, this.plugin));

        // Common implementations modules
        install(new LobbyRabbitModule());

        // Lobby modules
        install(new LobbyServerModule());
        install(new LobbyPlayerModule());
        install(new QueueModule());
        install(new LobbySelectorModule());
        install(new HeroModule());
        install(new MatchFoundModule());
        install(new TablistModule());
        install(new LobbyScoreboardModule());
        install(new AgoraChatModule());
        install(new HeroSelectionModule());
        install(new GlobalPlayerCountModule());
        install(new LobbySpawnModule());
    }

    @Provides
    @Singleton
    @LobbyName
    public String provideLobbyName() {
        return System.getenv("LOBBY_NAME");
    }
}
