package com.goneworlds.core.daemon.world;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RequiredArgsConstructor
public class WorldConfiguratorTask implements PostLoadTask {
    private static final Logger LOGGER = LoggerFactory.getLogger(WorldConfiguratorTask.class);

    private final WorldService worldService;
    private final WorldType worldType;
    private final WorldConfigurator worldConfigurator;

    @Override
    public void run() {
        World world = this.worldService.getWorld(this.worldType);
        LOGGER.info("Configuring world: {}", world.getName());
        this.worldConfigurator.configureWorld(world);
        LOGGER.info("Finished configuring world: {}", world.getName());
    }
}
