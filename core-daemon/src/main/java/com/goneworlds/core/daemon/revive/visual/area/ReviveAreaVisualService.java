package com.goneworlds.core.daemon.revive.visual.area;

import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaRepository;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Singleton
public class ReviveAreaVisualService {

    private final Plugin plugin;
    private final ReviveAreaVisualConfig config;
    private final Map<ReviveArea, ReviveAreaVisualEffect> areaEffects = new ConcurrentHashMap<>();
    private final Map<ReviveArea, Integer> playerCountInArea = new ConcurrentHashMap<>();

    private World world;

    @Inject
    public ReviveAreaVisualService(Plugin plugin, ReviveAreaVisualConfig config) {
        this.plugin = plugin;
        this.config = config;
    }

    public void initialize(@NotNull World world, @NotNull ReviveAreaRepository areaRepository) {
        this.world = world;

        // Create visual effects for all areas
        for (ReviveArea area : areaRepository.getAll()) {
            ReviveAreaVisualEffect effect = new ReviveAreaVisualEffect(plugin, area, world, config);
            areaEffects.put(area, effect);
            playerCountInArea.put(area, 0);
            effect.start();
        }
    }

    public void shutdown() {
        areaEffects.values().forEach(ReviveAreaVisualEffect::stop);
        areaEffects.clear();
        playerCountInArea.clear();
    }

    public void onPlayerEnterArea(@NotNull ReviveArea area) {
        int count = playerCountInArea.merge(area, 1, Integer::sum);
        ReviveAreaVisualEffect effect = areaEffects.get(area);
        if (effect != null) {
            effect.setHasPlayersInside(count > 0);
        }
    }

    public void onPlayerLeaveArea(@NotNull ReviveArea area) {
        int count = playerCountInArea.merge(area, -1, (old, dec) -> Math.max(0, old + dec));
        ReviveAreaVisualEffect effect = areaEffects.get(area);
        if (effect != null) {
            effect.setHasPlayersInside(count > 0);
        }
    }

    public void onReviveProgressionUpdated(@NotNull ReviveEntry entry, float progressRatio) {
        ReviveAreaVisualEffect effect = areaEffects.get(entry.area());
        if (effect != null) {
            effect.setProgress(progressRatio);
        }
    }

    public void onReviveProgressionStopped(@NotNull ReviveEntry entry) {
        ReviveAreaVisualEffect effect = areaEffects.get(entry.area());
        if (effect != null) {
            effect.resetProgress();
        }
    }

    public void onReviveCompleted(@NotNull ReviveEntry entry) {
        // The effect handles completion internally via setProgress(1.0f)
        // After animation, it resets itself
    }
}