package com.goneworlds.core.daemon.phase.running.resource;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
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

    private final World world;
    private final ResourceGeneration resourceGeneration;

    @Override
    public void run() {
        for (Map.Entry<ResourcePosition, ResourceType> entry : this.resourceGeneration.resources().entrySet()) {
            ResourcePosition position = entry.getKey();
            ResourceType type = entry.getValue();

            LOGGER.info("Setting block {} at position {}", type, position);
            this.world.getBlockAt(
                    position.x(),
                    position.y(),
                    position.z()
            ).setType(type.getMaterial());
        }
    }
}
