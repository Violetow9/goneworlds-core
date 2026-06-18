package com.goneworlds.core.daemon.cancel;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

/**
 * Created by Violetow9 on 05/01/2025
 */

@Singleton
public class CancelService {
    private static final Logger LOGGER = LoggerFactory.getLogger(CancelService.class);

    private final Set<CancelObserver> observers;

    @Inject
    public CancelService(Set<CancelObserver> observers) {
        this.observers = observers;
    }

    public void cancelGame(@NotNull CancelCause reason) {
        LOGGER.info("Cancelling game with reason: {}", reason);
        for (CancelObserver observer : this.observers) {
            observer.onCancel(reason);
        }
    }
}
