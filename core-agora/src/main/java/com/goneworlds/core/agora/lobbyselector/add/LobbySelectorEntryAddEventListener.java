package com.goneworlds.core.agora.lobbyselector.add;

import com.goneworlds.core.agora.lobbyselector.LobbySelectorRepository;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class LobbySelectorEntryAddEventListener implements Listener {
    private final LobbySelectorRepository lobbySelectorRepository;

    @Inject
    public LobbySelectorEntryAddEventListener(LobbySelectorRepository lobbySelectorRepository) {
        this.lobbySelectorRepository = lobbySelectorRepository;
    }

    @EventHandler
    public void onLobbySelectorEntryAdd(LobbySelectorEntryAddEvent event) {
        this.lobbySelectorRepository.save(event.getEntry());
    }
}
