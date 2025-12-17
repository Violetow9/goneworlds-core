package com.goneworlds.core.bukkit.player;

import com.goneworlds.core.bukkit.punishment.Punishment;
import com.goneworlds.core.bukkit.punishment.PunishmentType;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Iterator;
import java.util.List;

/**
 * Created by Violetow9 on 11/4/25
 */

@RequiredArgsConstructor
public class PlayerProfilePunishments implements Iterable<Punishment> {
    private final List<Punishment> punishments;

    public boolean isActive(@NotNull PunishmentType type) {
        return this.punishments.stream().anyMatch(punishment ->
                punishment.isActive() && punishment.type() == type
        );
    }

    public boolean isMuted() {
        return isActive(PunishmentType.MUTE);
    }

    public boolean isBanned() {
        return isActive(PunishmentType.BAN);
    }

    public boolean isWarned() {
        return isActive(PunishmentType.WARN);
    }

    @Override
    public @NotNull Iterator<Punishment> iterator() {
        return this.punishments.iterator();
    }
}
