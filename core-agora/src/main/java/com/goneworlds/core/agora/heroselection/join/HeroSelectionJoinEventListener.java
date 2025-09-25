package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 9/25/25
 */

public class HeroSelectionJoinEventListener implements Listener {

    @EventHandler
    public void onHeroSelectionJoinEvent(HeroSelectionJoinEvent event) {
        Player player = event.getPlayer();
        HeroSelection heroSelection = event.getHeroSelection();


    }
}
