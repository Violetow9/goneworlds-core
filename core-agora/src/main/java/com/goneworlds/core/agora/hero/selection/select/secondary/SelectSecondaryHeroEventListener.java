package com.goneworlds.core.agora.hero.selection.select.secondary;

import com.goneworlds.core.agora.hero.Hero;
import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.agora.hero.selection.confirm.HeroSelectionConfirmService;
import com.goneworlds.core.agora.hero.selection.confirm.HeroSelectionWaitConfirmButton;
import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.google.inject.Inject;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 1/20/25
 */

public class SelectSecondaryHeroEventListener implements Listener {
    private final HeroSelectionConfirmService heroSelectionConfirmService;

    @Inject
    public SelectSecondaryHeroEventListener(HeroSelectionConfirmService heroSelectionConfirmService) {
        this.heroSelectionConfirmService = heroSelectionConfirmService;
    }

    @EventHandler
    public void onSelectSecondary(SelectSecondaryHeroEvent event) {
        HeroSelectionQueueEntryMember queueEntryMember = event.getQueueEntryMember();
        Menu menu = event.getMenu();
        Hero hero = event.getHero();
        HeroSelection heroSelection = event.getHeroSelection();

        menu.set(queueEntryMember.getRow(), 2, MenuButton.of(hero::icon));

        if (queueEntryMember.isReady()) {
            menu.set(queueEntryMember.getRow(), 4, new HeroSelectionWaitConfirmButton(
                    this.heroSelectionConfirmService,
                    menu,
                    heroSelection,
                    queueEntryMember
            ));
        }
    }
}
