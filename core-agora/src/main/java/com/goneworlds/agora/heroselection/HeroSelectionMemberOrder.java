package com.goneworlds.agora.heroselection;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 24/11/2025
 */

public record HeroSelectionMemberOrder(int order) {

    public int value() {
        return this.order;
    }

    public int convertToMenuColumn(@NotNull HeroSelection heroSelection) {
        return switch (heroSelection.members().size()) {
            case 1 -> 4;
            case 2 -> order == 1 ? 3 : 5;
            case 3 -> switch (order) {
                case 1 -> 2;
                case 2 -> 4;
                case 3 -> 6;
                default -> throw new IllegalArgumentException(
                        "Invalid order " + order + " for group size 3"
                );
            };
            default ->
                    throw new IllegalArgumentException("Unsupported number of group members: " + heroSelection.members().size());
        };
    }
}
