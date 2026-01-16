package com.goneworlds.core.daemon.kit;

import org.jetbrains.annotations.NotNull;

public interface KitItemActionHandler {
    boolean handleAction(@NotNull KitItemActionContext context);
}
