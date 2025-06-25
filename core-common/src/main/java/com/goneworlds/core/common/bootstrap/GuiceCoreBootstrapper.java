package com.goneworlds.core.common.bootstrap;

import com.goneworlds.core.common.postloadtask.PostLoadTaskService;
import com.goneworlds.core.common.shutdownhook.ShutdownHookService;
import com.google.inject.*;
import com.google.inject.Module;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 15/08/2024
 */

@RequiredArgsConstructor
public class GuiceCoreBootstrapper implements CoreBootstrapper {
    private static final Logger LOGGER = LoggerFactory.getLogger(GuiceCoreBootstrapper.class);

    private final Module module;

    private Injector injector;

    @Override
    public void start() throws CoreBootstrapException {
        try {
            this.injector = Guice.createInjector(Stage.PRODUCTION, this.module);
        } catch (CreationException e) {
            LOGGER.error("Failed to create injector", e);
            throw new CoreBootstrapException(e);
        }

        PostLoadTaskService postLoadTaskService;
        try {
            postLoadTaskService = this.injector.getInstance(PostLoadTaskService.class);
        } catch (ConfigurationException | ProvisionException e) {
            LOGGER.error("Failed to get PostLoadTaskService", e);
            throw new CoreBootstrapException(e);
        }

        try {
            postLoadTaskService.run();
        } catch (Exception e) {
            LOGGER.error("Failed to run post load tasks", e);
            throw new CoreBootstrapException(e);
        }
    }

    @Override
    public void stop() {
        if (this.injector != null) {
            this.injector.getInstance(ShutdownHookService.class).run();
        }
    }
}
