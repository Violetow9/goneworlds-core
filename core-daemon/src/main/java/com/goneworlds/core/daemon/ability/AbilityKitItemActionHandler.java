package com.goneworlds.core.daemon.ability;

import com.goneworlds.core.daemon.ability.cooldown.CooldownService;
import com.goneworlds.core.daemon.kit.KitItemActionContext;
import com.goneworlds.core.daemon.kit.KitItemActionHandler;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class AbilityKitItemActionHandler implements KitItemActionHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(AbilityKitItemActionHandler.class);

    private final AbilityService abilityService;
    private final CooldownService cooldownService;

    @Inject
    public AbilityKitItemActionHandler(AbilityService abilityService, CooldownService cooldownService) {
        this.abilityService = abilityService;
        this.cooldownService = cooldownService;
    }

    @Override
    public boolean handleAction(@NotNull KitItemActionContext context) {
        GamePlayer gamePlayer = context.gamePlayer();
        List<Ability> abilities = gamePlayer.hero().abilities().findByAction(context.action());

        LOGGER.info("Player {} used action {} with {} abilities", gamePlayer.name(), context.action(), abilities.size());

        for (Ability ability : abilities) {
            if (this.cooldownService.isOnCooldown(gamePlayer.id(), ability.id())) {
                int remainingTicks = this.cooldownService.getRemainingTicks(gamePlayer.id(), ability.id());
                double remainingSeconds = remainingTicks / 20.0;
                gamePlayer.entity().sendMessage(Component.text(
                        String.format("%s on cooldown (%.1fs)", ability.name(), remainingSeconds),
                        NamedTextColor.RED
                ));
                return true;
            }

            this.abilityService.execute(gamePlayer, ability);
            this.cooldownService.setCooldown(gamePlayer.id(), ability.id(), ability.cooldownTicks());
        }

        return false;
    }
}
