package com.goneworlds.core.common.bootstrap;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 15/08/2024
 */

@RequiredArgsConstructor
public class LoggingCoreBootstrapper implements CoreBootstrapper {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingCoreBootstrapper.class);

    private final CoreBootstrapper coreBootstrapper;

    @Override
    public void start() throws CoreBootstrapException {
        LOGGER.info("Starting Core...");
        this.coreBootstrapper.start();
        LOGGER.info("Successfully started Core...");
    }

    @Override
    public void stop() {
        LOGGER.info("Stopping Core...");
        this.coreBootstrapper.stop();
        LOGGER.info("Successfully stopped Core...");
    }
}
