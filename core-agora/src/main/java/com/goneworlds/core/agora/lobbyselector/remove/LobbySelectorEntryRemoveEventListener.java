package com.goneworlds.core.agora.lobbyselector.remove;

import com.goneworlds.core.agora.lobbyselector.LobbySelectorRepository;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class LobbySelectorEntryRemoveEventListener implements Listener {
    private final LobbySelectorRepository lobbySelectorRepository;

    @Inject
    public LobbySelectorEntryRemoveEventListener(LobbySelectorRepository lobbySelectorRepository) {
        this.lobbySelectorRepository = lobbySelectorRepository;
    }

    @EventHandler
    public void onLobbySelectorEntryRemove(LobbySelectorEntryRemoveEvent event) {
        this.lobbySelectorRepository.deleteById(event.getId());
    }
}
