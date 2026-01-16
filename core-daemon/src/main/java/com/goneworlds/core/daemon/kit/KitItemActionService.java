package com.goneworlds.core.daemon.kit;

import com.goneworlds.core.daemon.ability.AbilityService;
import com.goneworlds.core.daemon.ability.cooldown.CooldownService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

public class KitItemActionService {
    private final AbilityService abilityService;
    private final CooldownService cooldownService;

    @Inject
    public KitItemActionService(AbilityService abilityService, CooldownService cooldownService) {
        this.abilityService = abilityService;
        this.cooldownService = cooldownService;
    }

    public boolean actionItem(@NotNull GamePlayer gamePlayer, @NotNull KitItem item, @NotNull KitItemActionContext context) {
        item.actionHandler().handleAction(context);


        return true;
    }
}
