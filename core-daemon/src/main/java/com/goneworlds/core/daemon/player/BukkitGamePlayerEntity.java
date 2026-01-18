package com.goneworlds.core.daemon.player;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@RequiredArgsConstructor
public class BukkitGamePlayerEntity implements GamePlayerEntity {
    private final PlayerAdapter playerAdapter;
    private final UUID playerId;

    @Override
    public void sendMessage(@NotNull Component message) {
        this.playerAdapter.fromUuid(this.playerId).ifPresent(player -> player.sendMessage(message));
    }

    @Override
    public void sendActionBar(@NotNull Component message) {
        this.playerAdapter.fromUuid(this.playerId).ifPresent(player -> player.sendActionBar(message));
    }

    @Override
    public void applySpeedBoost(double speedMultiplier) {
        float walkSpeed = (float) (0.2f * speedMultiplier);
        if (walkSpeed > 1.0f) {
            walkSpeed = 1.0f;
        }
        float finalWalkSpeed = walkSpeed;
        this.playerAdapter.fromUuid(this.playerId).ifPresent(player -> player.setWalkSpeed(finalWalkSpeed));
    }

    @Override
    public void increaseHealth(int amount) {
        Player player = this.playerAdapter.fromUuid(this.playerId).orElseThrow();
        AttributeInstance healthAttribute = player.getAttribute(Attribute.MAX_HEALTH);

        if (healthAttribute == null) {
            player.registerAttribute(Attribute.MAX_HEALTH);
            healthAttribute = player.getAttribute(Attribute.MAX_HEALTH);
        }
        healthAttribute.setBaseValue(healthAttribute.getValue() + amount);

        player.setHealth(healthAttribute.getValue());
    }
}
