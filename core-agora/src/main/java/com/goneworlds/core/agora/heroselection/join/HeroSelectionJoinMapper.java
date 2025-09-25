package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.agora.heroselection.select.SelectHeroPriority;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionJoinResponse;
import org.jetbrains.annotations.NotNull;

import java.util.EnumMap;
import java.util.UUID;

/**
 * Created by Violetow9 on 7/1/25
 */

public class HeroSelectionJoinMapper {

    public @NotNull HeroSelection fromProto(
            @NotNull UUID playerId,
            @NotNull HeroSelectionJoinResponse.Success success
    ) {
        return new HeroSelection(
                playerId,
                new HeroSelectionQueueEntry(
                        UUID.fromString(success.getLeaderId()),
                        success.getMembersList().stream()
                                .map(this::fromProto)
                                .toList()
                )
        );
    }

    private @NotNull HeroSelectionQueueEntryMember fromProto(
            @NotNull HeroSelectionJoinResponse.Success.Member member
    ) {
        return new HeroSelectionQueueEntryMember(
                UUID.fromString(member.getId()),
                member.getName(),
                0,
                new EnumMap<>(SelectHeroPriority.class)
        );
    }
}