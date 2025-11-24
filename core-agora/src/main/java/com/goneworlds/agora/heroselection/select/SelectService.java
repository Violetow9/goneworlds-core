package com.goneworlds.agora.heroselection.select;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionMember;
import com.goneworlds.agora.heroselection.HeroSelectionRepository;
import com.goneworlds.core.common.rabbitmq.publisher.AstraeusRabbitPublisher;
import com.goneworlds.proto.eventmeta.EventOptionsProto;
import com.goneworlds.proto.heroselection.HeroSelectionSelectedEvent;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginManager;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class SelectService {
    private final PluginManager pluginManager;
    private final AstraeusRabbitPublisher rabbitPublisher;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public SelectService(
            PluginManager pluginManager,
            AstraeusRabbitPublisher rabbitPublisher,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.pluginManager = pluginManager;
        this.rabbitPublisher = rabbitPublisher;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void select(
            @NotNull Player player,
            @NotNull Hero hero
    ) {
        HeroSelection heroSelection = this.heroSelectionRepository.getByPlayerId(player.getUniqueId()).orElseThrow();
        HeroSelectionMember member = heroSelection.getMemberById(player.getUniqueId()).orElseThrow();

        if (member.isHeroSelected(hero)) {
            return;
        }

        SelectPriority priority = switch (member.selectedHeroes().size()) {
            case 0 -> SelectPriority.PRIMARY;
            case 1 -> SelectPriority.SECONDARY;
            case 2 -> SelectPriority.TERTIARY;
            default -> throw new IllegalStateException("Member has already selected maximum number of heroes");
        };

        this.pluginManager.callEvent(new SelectEvent(player, member, hero, priority));

        this.rabbitPublisher.publishMessage(
                "",
                HeroSelectionSelectedEvent.getDescriptor()
                        .getOptions().getExtension(EventOptionsProto.routingKey),
                HeroSelectionSelectedEvent.newBuilder()
                        .setPlayerId(player.getUniqueId().toString())
                        .setHeroId(hero.id())
                        .build()
                        .toByteArray()
        );
    }
}
