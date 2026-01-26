package com.goneworlds.core.daemon.revive.menu;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.*;

@Singleton
public class ReviveMenuEntryRepository {
    private final Map<UUID, ReviveMenuEntry> entries = new HashMap<>();

    public @NotNull Optional<ReviveMenuEntry> getEntry(@NotNull UUID playerId) {
        return Optional.ofNullable(this.entries.get(playerId));
    }

    public @NotNull Collection<ReviveMenuEntry> getAllEntries() {
        return Collections.unmodifiableCollection(this.entries.values());
    }

    public void addEntry(@NotNull ReviveMenuEntry entry) {
        this.entries.put(entry.initiator().id(), entry);
    }

    public void remove(@NotNull UUID playerId) {
        this.entries.remove(playerId);
    }
}
