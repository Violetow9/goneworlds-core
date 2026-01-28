package com.goneworlds.core.daemon.kit;

import org.jetbrains.annotations.NotNull;

public class NoKitItemActionHandler implements KitItemActionHandler {
    
    @Override
    public boolean handleAction(@NotNull KitItemActionContext context) {
        return false;
    }
}
