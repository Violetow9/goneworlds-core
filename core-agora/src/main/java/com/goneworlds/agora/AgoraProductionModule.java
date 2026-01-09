package com.goneworlds.agora;

import com.goneworlds.core.bukkit.CoreBukkitProductionModule;
import com.google.inject.AbstractModule;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 09/01/2026
 */

@RequiredArgsConstructor
public class AgoraProductionModule extends AbstractModule {
    private final Plugin plugin;

    @Override
    protected void configure() {
        install(new CoreBukkitProductionModule());
        
        install(new AgoraCommonModule(this.plugin));
    }
}
