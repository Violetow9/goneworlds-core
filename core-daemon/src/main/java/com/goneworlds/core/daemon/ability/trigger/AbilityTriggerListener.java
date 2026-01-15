package com.goneworlds.core.daemon.ability.trigger;

import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.ability.AbilityService;
import com.goneworlds.core.daemon.ability.cooldown.CooldownService;
import com.goneworlds.core.daemon.kit.identity.KitItemIdentityService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class AbilityTriggerListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(AbilityTriggerListener.class);

    private final AbilityService abilityService;
    private final KitItemIdentityService kitItemIdentityService;
    private final CooldownService cooldownService;

    @Inject
    public AbilityTriggerListener(
            AbilityService abilityService,
            KitItemIdentityService kitItemIdentityService,
            CooldownService cooldownService
    ) {
        this.abilityService = abilityService;
        this.kitItemIdentityService = kitItemIdentityService;
        this.cooldownService = cooldownService;
    }

    @EventHandler(priority = EventPriority.NORMAL)
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = event.getItem();

        if (item == null) return;

        String abilityId = this.kitItemIdentityService.getAbilityId(item).orElse(null);
        if (abilityId == null) return;

        Ability ability = this.abilityService.findById(abilityId).orElse(null);
        if (ability == null) return;

        boolean sneaking = player.isSneaking();
        LOGGER.info("Player {} triggered ability {} (action: {} isRightClick: {}, isLeftClick: {}, sneaking: {})",
                player.getName(),
                abilityId,
                event.getAction(),
                event.getAction().isRightClick(),
                event.getAction().isLeftClick(),
                sneaking
        );

        if (!ability.trigger().matches(event.getAction(), sneaking)) {
            return;
        }

        LOGGER.info("Player {} activated ability {}", player.getName(), abilityId);

        event.setCancelled(true);

        if (this.cooldownService.isOnCooldown(player.getUniqueId(), abilityId)) {
            int remainingTicks = this.cooldownService.getRemainingTicks(player.getUniqueId(), abilityId);
            double remainingSeconds = remainingTicks / 20.0;
            player.sendActionBar(Component.text(
                    String.format("%s on cooldown (%.1fs)", ability.name(), remainingSeconds),
                    NamedTextColor.RED
            ));
            return;
        }

        this.abilityService.execute(player, ability);
        this.cooldownService.setCooldown(player.getUniqueId(), abilityId, ability.cooldownTicks());
    }
}
