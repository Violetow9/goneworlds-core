package com.goneworlds.core.bukkit.player;

import com.goneworlds.core.bukkit.punishment.Punishment;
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

    public boolean isMuted() {
        return false;
    }

    @Override
    public @NotNull Iterator<Punishment> iterator() {
        return this.punishments.iterator();
    }
}
