package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.hero.HeroMapper;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileMapper;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by Violetow9 on 21/11/2025
 */

public class HeroSelectionMapper {
    private final PlayerProfileMapper playerProfileMapper;
    private final HeroMapper heroMapper;

    @Inject
    public HeroSelectionMapper(
            PlayerProfileMapper playerProfileMapper,
            HeroMapper heroMapper
    ) {
        this.playerProfileMapper = playerProfileMapper;
        this.heroMapper = heroMapper;
    }

    public @NotNull HeroSelection fromProto(@NotNull com.goneworlds.proto.heroselection.HeroSelection proto) {
        List<HeroSelectionMember> members = new ArrayList<>();

        for (com.goneworlds.proto.heroselection.HeroSelection.Member protoMember : proto.getMembersList()) {
            int column = switch (proto.getMembersCount()) {
                case 1 -> 4;
                case 2 -> protoMember.getOrder() == 1 ? 3 : 5;
                case 3 -> switch (protoMember.getOrder()) {
                    case 1 -> 2;
                    case 2 -> 4;
                    case 3 -> 6;
                    default -> throw new IllegalArgumentException(
                            "Invalid column " + protoMember.getOrder() + " for group size 3"
                    );
                };
                default ->
                        throw new IllegalArgumentException("Unsupported number of group members: " + proto.getMembersCount());
            };
            HeroSelectionMember member = new HeroSelectionMember(
                    this.playerProfileMapper.fromProto(protoMember.getProfile()),
                    protoMember.getHeroesList().stream()
                            .map(this.heroMapper::fromProto)
                            .collect(Collectors.toCollection(ArrayList::new)),
                    column
            );
            members.add(member);
        }

        PlayerProfile leaderProfile = this.playerProfileMapper.fromProto(proto.getLeader());
        HeroSelectionMember leaderMember = members.stream()
                .filter(heroSelectionMember ->
                        heroSelectionMember.profile().id().equals(leaderProfile.id()))
                .findFirst()
                .orElseThrow();

        return new HeroSelection(leaderMember, members);
    }
}
