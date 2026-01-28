package com.goneworlds.core.daemon.resource;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.daemon.world.GameWorldConfigurator;
import com.goneworlds.core.daemon.world.WorldService;
import com.goneworlds.core.daemon.world.WorldType;
import lombok.RequiredArgsConstructor;
import org.bukkit.World;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * Created by Violetow9 on 22/01/2025
 */

@RequiredArgsConstructor
public class ResourceGenerateTask implements PostLoadTask {
    private static final Logger LOGGER = LoggerFactory.getLogger(ResourceGenerateTask.class);

    private final WorldService worldService;
    private final ResourceGeneration resourceGeneration;

    @Override
    public void run() {
        World world = this.worldService.loadOrCreateWorld(WorldType.GAME, new GameWorldConfigurator());

        for (Map.Entry<ResourcePosition, ResourceType> entry : this.resourceGeneration.resources().entrySet()) {
            ResourcePosition position = entry.getKey();
            ResourceType type = entry.getValue();

            LOGGER.info("Setting block {} at position {}", type, position);
            world.getBlockAt(
                    position.x(),
                    position.y(),
                    position.z()
            ).setType(type.getMaterial());
        }
    }
}
