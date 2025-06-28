package com.goneworlds.core.agora.hero.selection.select;

import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.SelectHeroMessage;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.MemberSelectHeroMessage;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Created by Violetow9 on 28/06/2025
 */

public class SelectHeroPriorityMapper {

    public @NotNull Optional<SelectHeroMessage.Priority> toProto(@NotNull SelectHeroPriority priority) {
        return switch (priority) {
            case PRIMARY -> Optional.of(SelectHeroMessage.Priority.PRIORITY_PRIMARY);
            case SECONDARY -> Optional.of(SelectHeroMessage.Priority.PRIORITY_SECONDARY);
            case TERTIARY -> Optional.of(SelectHeroMessage.Priority.PRIORITY_TERTIARY);
            default -> Optional.empty();
        };
    }

    public @NotNull Optional<SelectHeroPriority> fromProto(@NotNull MemberSelectHeroMessage.Priority priority) {
        return switch (priority) {
            case PRIORITY_PRIMARY -> Optional.of(SelectHeroPriority.PRIMARY);
            case PRIORITY_SECONDARY -> Optional.of(SelectHeroPriority.SECONDARY);
            case PRIORITY_TERTIARY -> Optional.of(SelectHeroPriority.TERTIARY);
            default -> Optional.empty();
        };
    }
}
