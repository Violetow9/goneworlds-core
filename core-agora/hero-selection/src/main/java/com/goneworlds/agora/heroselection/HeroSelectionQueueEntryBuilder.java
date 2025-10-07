package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.heroselection.select.SelectPriority;
import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * Created by Violetow9 on 10/7/25
 */

public class HeroSelectionQueueEntryBuilder {
    private final UUID leaderId;
    private final int groupSize;
    private final List<Integer> columns;
    private final List<HeroSelectionQueueEntryMember> members;

    public HeroSelectionQueueEntryBuilder(int groupSize, @NotNull UUID leaderId) {
        this.groupSize = groupSize;
        this.leaderId = leaderId;
        this.columns = determineColumns(groupSize);
        this.members = new ArrayList<>(groupSize);
    }

    public void addMember(
            @NotNull UUID id,
            @NotNull String name,
            int order
    ) {
        int column = columnFor(this.groupSize, order, this.columns);
        this.members.add(new HeroSelectionQueueEntryMember(
                id,
                name,
                column,
                new EnumMap<>(SelectPriority.class)
        ));
    }

    public @NotNull HeroSelectionQueueEntry build() {
        return new HeroSelectionQueueEntry(
                this.leaderId,
                this.members
        );
    }

    /**
     * Colonnes disponibles en fonction de la taille du groupe.
     * Ex.: 1 → [4] (centre), 2 → [3,5], 3 → [2,4,6]
     */
    private @NotNull List<Integer> determineColumns(int groupSize) {
        return switch (groupSize) {
            case 1 -> Collections.singletonList(4);
            case 2 -> Arrays.asList(3, 5);
            case 3 -> Arrays.asList(2, 4, 6);
            default -> throw new IllegalArgumentException(
                    "Unsupported number of group members: " + groupSize
            );
        };
    }

    /**
     * Mappe l'order (1..N) vers la colonne correspondante dans la liste "columns".
     * order = 1 → columns.get(0), order = 2 → columns.get(1), etc.
     */
    private int columnFor(int groupSize, int order, @NotNull List<Integer> columns) {
        if (order < 1 || order > groupSize) {
            throw new IllegalArgumentException(
                    "Invalid order " + order + " for group size " + groupSize
            );
        }
        return columns.get(order - 1);
    }
}
