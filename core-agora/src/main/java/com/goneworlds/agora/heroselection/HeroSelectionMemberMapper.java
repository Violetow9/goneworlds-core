package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.hero.HeroMapper;
import com.goneworlds.core.bukkit.player.PlayerProfileMapper;
import com.goneworlds.proto.heroselection.HeroSelection;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 * Created by Violetow9 on 21/11/2025
 */

public class HeroSelectionMemberMapper {
    private final PlayerProfileMapper playerProfileMapper;
    private final HeroMapper heroMapper;

    @Inject
    public HeroSelectionMemberMapper(PlayerProfileMapper playerProfileMapper, HeroMapper heroMapper) {
        this.playerProfileMapper = playerProfileMapper;
        this.heroMapper = heroMapper;
    }

    public @NotNull HeroSelectionMember fromProto(@NotNull HeroSelection.Member proto) {
        return new HeroSelectionMember(
                this.playerProfileMapper.fromProto(proto.getProfile()),
                proto.getHeroesList().stream()
                        .map(this.heroMapper::fromProto)
                        .collect(Collectors.toCollection(ArrayList::new)),
                proto.getOrder()
        );
    }
}
