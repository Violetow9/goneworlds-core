package com.goneworlds.core.agora.lobbyselector.update;

import com.goneworlds.core.agora.lobbyselector.LobbySelectorEntry;
import com.goneworlds.core.agora.lobbyselector.LobbySelectorRepository;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class LobbySelectorEntriesUpdatedEventListener implements Listener {
    private final LobbySelectorRepository lobbySelectorRepository;

    @Inject
    public LobbySelectorEntriesUpdatedEventListener(LobbySelectorRepository lobbySelectorRepository) {
        this.lobbySelectorRepository = lobbySelectorRepository;
    }

    @EventHandler
    public void onLobbySelectorEntriesUpdated(LobbySelectorEntriesUpdateEvent event) {
        for (LobbySelectorEntry entry : event.getEntries()) {
            this.lobbySelectorRepository.update(entry);
        }
    }
}
