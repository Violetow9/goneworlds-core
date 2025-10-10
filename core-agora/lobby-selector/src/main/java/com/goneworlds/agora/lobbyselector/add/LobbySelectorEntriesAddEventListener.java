package com.goneworlds.agora.lobbyselector.add;

import com.goneworlds.agora.lobbyselector.LobbySelectorEntry;
import com.goneworlds.agora.lobbyselector.LobbySelectorRepository;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class LobbySelectorEntriesAddEventListener implements Listener {
    private final LobbySelectorRepository lobbySelectorRepository;

    @Inject
    public LobbySelectorEntriesAddEventListener(LobbySelectorRepository lobbySelectorRepository) {
        this.lobbySelectorRepository = lobbySelectorRepository;
    }

    @EventHandler
    public void onLobbySelectorEntriesAdd(LobbySelectorEntriesAddEvent event) {
        for (LobbySelectorEntry entry : event.getEntries()) {
            this.lobbySelectorRepository.save(entry);
        }
    }
}
