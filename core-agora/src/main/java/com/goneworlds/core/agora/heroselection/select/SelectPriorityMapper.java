package com.goneworlds.core.agora.heroselection.select;

import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionSelectHeroResponse;
import com.goneworlds.proto.lobby.HeroSelectionMemberSelectedEvent;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 28/06/2025
 */

public class SelectPriorityMapper {

    public @NotNull Optional<SelectPriority> fromProto(@NotNull HeroSelectionMemberSelectedEvent.Priority priority) {
        return switch (priority) {
            case PRIORITY_PRIMARY -> Optional.of(SelectPriority.PRIMARY);
            case PRIORITY_SECONDARY -> Optional.of(SelectPriority.SECONDARY);
            case PRIORITY_TERTIARY -> Optional.of(SelectPriority.TERTIARY);
            default -> Optional.empty();
        };
    }

    public @NotNull Optional<SelectPriority> fromProto(@NotNull HeroSelectionSelectHeroResponse.Success.Priority proto) {
        return switch (proto) {
            case PRIORITY_PRIMARY -> Optional.of(SelectPriority.PRIMARY);
            case PRIORITY_SECONDARY -> Optional.of(SelectPriority.SECONDARY);
            case PRIORITY_TERTIARY -> Optional.of(SelectPriority.TERTIARY);
            default -> Optional.empty();
        };
    }
}
