package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 9/25/25
 */

public class LeaderJoinEventListener implements Listener {
    private final JoinMenuOpener joinMenuOpener;

    @Inject
    public LeaderJoinEventListener(JoinMenuOpener joinMenuOpener) {
        this.joinMenuOpener = joinMenuOpener;
    }

    @EventHandler
    public void onHeroSelectionJoinEvent(LeaderJoinEvent event) {
        Player player = event.getPlayer();
        HeroSelectionQueueEntry queueEntry = event.getQueueEntry();

        this.joinMenuOpener.openMenu(player, queueEntry);
    }
}
