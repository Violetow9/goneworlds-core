package com.goneworlds.core.common.shutdownhook;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

/**
 * Created by Violetow9 (Paquito) on 29/04/2024
 */

@Singleton
public class ShutdownHookService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ShutdownHookService.class);

    private final Set<ShutdownHook> hooks;

    @Inject
    public ShutdownHookService(Set<ShutdownHook> hooks) {
        this.hooks = hooks;
    }

    public void run() {
        LOGGER.info("Running {} shutdown-hook tasks", this.hooks.size());

        int i = 1;
        for (ShutdownHook hook : this.hooks) {
            LOGGER.info("Running shutdown-hook task ({}) {}", i++, hook.getClass().getSimpleName());
            hook.run();
        }

        LOGGER.info("Finished running shutdown-hook tasks");
    }
}
