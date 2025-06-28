package com.goneworlds.core.agora.hero.selection.select;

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

public class SelectHeroEventListener implements Listener {
    private final HeroSelectionConfirmService heroSelectionConfirmService;

    @Inject
    public SelectHeroEventListener(HeroSelectionConfirmService heroSelectionConfirmService) {
        this.heroSelectionConfirmService = heroSelectionConfirmService;
    }

    @EventHandler
    public void onSelectHero(SelectHeroEvent event) {
        HeroSelectionQueueEntryMember queueEntryMember = event.getQueueEntryMember();
        Menu menu = event.getMenu();
        Hero hero = event.getHero();
        HeroSelection heroSelection = event.getHeroSelection();

        menu.set(
                queueEntryMember.column(),
                event.getPriority().getColumn(),
                MenuButton.of(hero::icon)
        );

        if (queueEntryMember.isReady()) {
            menu.set(queueEntryMember.column(), 4, new HeroSelectionWaitConfirmButton(
                    this.heroSelectionConfirmService,
                    menu,
                    heroSelection,
                    queueEntryMember
            ));
        }
    }
}
