package com.goneworlds.agora.heroselection.clear;

import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionQueueEntryMember;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.UUID;

/**
 * Created by Violetow9 on 9/26/25
 */

public class MemberClearEventListener implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(MemberClearEventListener.class);

    private final HeroSelectionRepository heroSelectionRepository;
    private final ClearMenu clearMenu;

    @Inject
    public MemberClearEventListener(
            HeroSelectionRepository heroSelectionRepository,
            ClearMenu clearMenu
    ) {
        this.heroSelectionRepository = heroSelectionRepository;
        this.clearMenu = clearMenu;
    }

    @EventHandler
    public void onClear(MemberClearEvent event) {
        Player player = event.getPlayer();
        UUID memberId = event.getMemberId();

        HeroSelection heroSelection = this.heroSelectionRepository
                .getByPlayerId(player.getUniqueId())
                .orElse(null);

        if (heroSelection == null) {
            LOGGER.warn("No hero selection found for player {}", player.getUniqueId());
            return;
        }

        HeroSelectionQueueEntryMember entryMember = heroSelection.queueEntry()
                .member(memberId)
                .orElse(null);
        if (entryMember == null) {
            LOGGER.warn(
                    "No queue entry member found for memberId {} in hero selection for player {}",
                    memberId,
                    player.getUniqueId()
            );
            return;
        }

        this.clearMenu.clear(heroSelection.menu(), entryMember);
    }
}
