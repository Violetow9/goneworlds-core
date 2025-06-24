package com.goneworlds.core.agora;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 20/01/2025
 */

public class LobbyWorldTask implements PostLoadTask {
    private final Plugin plugin;

    @Inject
    public LobbyWorldTask(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        for (World world : this.plugin.getServer().getWorlds()) {
            
        }
    }
}
