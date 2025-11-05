package com.goneworlds.core.daemon.resource;

import com.comphenix.protocol.ProtocolManager;
import com.google.inject.Inject;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/**
 * Created by Violetow9 on 11/5/25
 */

public class ResourceBreakAnimationService {
    private final HashMap<UUID, Long> nextPhase = new HashMap<>();
    private final HashMap<Location, Integer> blockStages = new HashMap<>();

    private final ProtocolManager protocolManager;

    @Inject
    public ResourceBreakAnimationService(ProtocolManager protocolManager) {
        this.protocolManager = protocolManager;
    }

    public long getNextPhase(Player player) {
        return this.nextPhase.get(player.getUniqueId());
    }

    public boolean updatePhaseCooldown(Player player) {
        List<UUID> toRemove = new ArrayList<>();
        this.nextPhase.forEach((uuid, phase) -> {
            if (phase <= System.currentTimeMillis()) {
                toRemove.add(uuid);
            }
        });

        toRemove.forEach(this.nextPhase::remove);
        if (this.nextPhase.containsKey(player.getUniqueId())) {
            return false;
        }
        nextPhase(player);
        return true;
    }

    public void nextPhase(Player player) {
        this.nextPhase.put(
                player.getUniqueId(),
                System.currentTimeMillis() + 400
        );
    }
    
    public boolean updateAndNextPhase(Player player) {
        if (updatePhaseCooldown(player)) {
            nextPhase(player);
            return true;
        }
        return false;
    }
}
