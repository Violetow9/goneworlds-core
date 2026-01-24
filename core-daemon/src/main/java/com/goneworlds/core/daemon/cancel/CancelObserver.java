package com.goneworlds.core.daemon.cancel;

import org.jetbrains.annotations.NotNull;

public interface CancelObserver {
    void onCancel(@NotNull CancelCause cause);
}
