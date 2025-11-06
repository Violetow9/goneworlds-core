package com.goneworlds.core.agora.heroselection;

import com.goneworlds.core.agora.hero.Hero;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Created by Violetow9 on 08/01/2025
 */

public record HeroSelectionQueueEntry(
        @NotNull UUID leaderId,
        @NotNull List<Member> members
) {

    public @NotNull Optional<Member> member(@NotNull UUID playerId) {
        return this.members.stream()
                .filter(member -> member.id().equals(playerId))
                .findFirst();
    }

    public record Member(
            @NotNull UUID id,
            @NotNull String name,
            @NotNull List<Hero> selectedHeroes,
            int column
    ) {

        public boolean isHeroSelected(@NotNull Hero hero) {
            return this.selectedHeroes.contains(hero);
        }

        public void clearSelection() {
            this.selectedHeroes.clear();
        }

        public void selectHero(@NotNull Hero hero) {
            this.selectedHeroes.add(hero);
        }
    }
}
