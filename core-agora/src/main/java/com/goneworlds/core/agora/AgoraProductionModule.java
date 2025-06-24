package com.goneworlds.core.agora;

import com.goneworlds.core.agora.chat.ChatProductionModule;
import com.goneworlds.core.agora.global.GlobalPlayerCountProductionModule;
import com.goneworlds.core.agora.hero.HeroProductionModule;
import com.goneworlds.core.agora.lobbyselector.LobbySelectorProductionModule;
import com.goneworlds.core.agora.match.MatchProductionModule;
import com.goneworlds.core.agora.player.LobbyPlayerProductionModule;
import com.goneworlds.core.agora.queue.QueueProductionModule;
import com.goneworlds.core.agora.rabbit.LobbyRabbitModule;
import com.goneworlds.core.agora.server.LobbyServerModule;
import com.goneworlds.core.bukkit.CoreBukkitProductionModule;
import com.google.inject.AbstractModule;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class AgoraProductionModule extends AbstractModule {
    private final Plugin plugin;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreBukkitProductionModule());

        // Lobby modules
        install(new AgoraCommonModule(this.plugin));
        install(new LobbyRabbitModule());
        install(new QueueProductionModule());
        install(new LobbyServerModule());
        install(new LobbyPlayerProductionModule());
        install(new HeroProductionModule());
        install(new MatchProductionModule());
        install(new LobbySelectorProductionModule());
        install(new ChatProductionModule());
        install(new GlobalPlayerCountProductionModule());
    }
}
