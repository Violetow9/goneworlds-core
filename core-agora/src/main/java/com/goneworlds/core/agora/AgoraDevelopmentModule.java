package com.goneworlds.core.agora;

import com.goneworlds.core.agora.chat.ChatDevelopmentModule;
import com.goneworlds.core.agora.hero.HeroDevelopmentModule;
import com.goneworlds.core.agora.lobbyselector.LobbySelectorDevelopmentModule;
import com.goneworlds.core.agora.player.LobbyPlayerDevelopmentModule;
import com.goneworlds.core.agora.queue.QueueDevelopmentModule;
import com.goneworlds.core.bukkit.CoreBukkitDevelopmentModule;
import com.google.inject.AbstractModule;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 12/24/24
 */

@RequiredArgsConstructor
public class AgoraDevelopmentModule extends AbstractModule {
    private final Plugin plugin;

    @Override
    protected void configure() {
        // Common modules
        install(new CoreBukkitDevelopmentModule());

        // Lobby modules
        install(new AgoraCommonModule(this.plugin));
        install(new QueueDevelopmentModule());
        install(new LobbyPlayerDevelopmentModule());
        install(new HeroDevelopmentModule());
        install(new LobbySelectorDevelopmentModule());
        install(new ChatDevelopmentModule());
    }
}
