package com.goneworlds.core.hermes.bukkitserver;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;

/**
 * Created by Violetow9 (Paquito) on 27/04/2024
 */

public class BukkitServerFetchPostLoadTask implements PostLoadTask {
    private final BukkitServerService bukkitServerService;
    private final BukkitServerRepository bukkitServerRepository;

    @Inject
    public BukkitServerFetchPostLoadTask(
            BukkitServerService bukkitServerService,
            BukkitServerRepository bukkitServerRepository
    ) {
        this.bukkitServerService = bukkitServerService;
        this.bukkitServerRepository = bukkitServerRepository;
    }

    @Override
    public void run() {
        this.bukkitServerRepository.findAll().thenAccept(bukkitServers -> {
            for (BukkitServer bukkitServer : bukkitServers) {
                this.bukkitServerService.registerServer(bukkitServer);
            }
        });
    }
}
