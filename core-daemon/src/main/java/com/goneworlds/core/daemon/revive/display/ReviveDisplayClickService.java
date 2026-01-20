package com.goneworlds.core.daemon.revive.display;

import org.jetbrains.annotations.NotNull;

public class ReviveDisplayClickService {

    public void clickOnDisplay(@NotNull ReviveDisplayEntry displayEntry, @NotNull ReviveDisplay display) {
        display.clickHandler().handleClick(displayEntry.initiator());
    }
}
