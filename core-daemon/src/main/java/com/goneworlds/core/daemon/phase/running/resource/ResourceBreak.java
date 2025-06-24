package com.goneworlds.core.daemon.phase.running.resource;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

/**
 * Created by Violetow9 on 26/05/2025
 */

@RequiredArgsConstructor
@Getter
public class ResourceBreak {
    private final Player player;
    private final Block block;
    private final int taskId = 0;
    private int stage = 0;

    public void incrementStage() {
        this.stage++;
    }
}
