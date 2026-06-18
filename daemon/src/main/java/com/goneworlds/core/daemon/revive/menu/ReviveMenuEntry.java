package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class ReviveMenuEntry {
    private final GamePlayer initiator;
    private final ReviveArea area;
    private final Menu menu;
    private final Map<UUID, Integer> teammateSlots;

    public ReviveMenuEntry(
            @NotNull GamePlayer initiator,
            @NotNull ReviveArea area,
            @NotNull Menu menu
    ) {
        this.initiator = initiator;
        this.area = area;
        this.menu = menu;
        this.teammateSlots = new ConcurrentHashMap<>();
    }

    public @NotNull GamePlayer initiator() {
        return this.initiator;
    }

    public @NotNull ReviveArea area() {
        return this.area;
    }

    public @NotNull Menu menu() {
        return this.menu;
    }

    public void addTeammateSlot(@NotNull UUID teammateId, int slot) {
        this.teammateSlots.put(teammateId, slot);
    }

    public @NotNull Optional<Integer> getTeammateSlot(@NotNull UUID teammateId) {
        return Optional.ofNullable(this.teammateSlots.get(teammateId));
    }

    public void removeTeammateSlot(@NotNull UUID teammateId) {
        this.teammateSlots.remove(teammateId);
    }

    public int getNextAvailableSlot() {
        return this.teammateSlots.size();
    }
}
