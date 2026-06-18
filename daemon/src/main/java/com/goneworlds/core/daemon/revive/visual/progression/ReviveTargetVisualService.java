// ==================== ReviveTargetVisualService.java (modifié) ====================
package com.goneworlds.core.daemon.revive.visual.progression;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Singleton
public class ReviveTargetVisualService {

    private final Plugin plugin;
    private final PlayerAdapter playerAdapter;
    private final Map<UUID, ReviveTargetVisualEffect> activeEffects = new ConcurrentHashMap<>();

    @Inject
    public ReviveTargetVisualService(Plugin plugin, PlayerAdapter playerAdapter) {
        this.plugin = plugin;
        this.playerAdapter = playerAdapter;
    }

    public void startEffect(@NotNull GamePlayer target) {
        Player player = playerAdapter.fromUuid(target.id()).orElse(null);
        if (player == null) return;

        stopEffect(target);

        ReviveTargetVisualEffect effect = new ReviveTargetVisualEffect(plugin, player);
        activeEffects.put(target.id(), effect);
        effect.start();
    }

    public void updateProgress(@NotNull GamePlayer target, float progress) {
        ReviveTargetVisualEffect effect = activeEffects.get(target.id());

        if (effect == null && progress > 0) {
            startEffect(target);
            effect = activeEffects.get(target.id());
        }

        if (effect != null) {
            effect.setProgress(progress);
        }
    }

    /**
     * Called when revive completes. Triggers celebration effect for 3 seconds.
     */
    public void completeEffect(@NotNull GamePlayer target) {
        ReviveTargetVisualEffect effect = activeEffects.remove(target.id());
        if (effect != null) {
            effect.complete(); // Will auto-stop after 3 seconds
        }
    }

    /**
     * Immediately stops the effect (used when revive is cancelled).
     */
    public void stopEffect(@NotNull GamePlayer target) {
        ReviveTargetVisualEffect effect = activeEffects.remove(target.id());
        if (effect != null) {
            effect.stop();
        }
    }

    public void shutdown() {
        activeEffects.values().forEach(ReviveTargetVisualEffect::stop);
        activeEffects.clear();
    }
}