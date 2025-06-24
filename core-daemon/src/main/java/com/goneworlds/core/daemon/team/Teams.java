package com.goneworlds.core.daemon.team;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Created by Violetow9 on 4/29/25
 */

@RequiredArgsConstructor
public class Teams implements Iterable<Team> {
    private final Set<Team> teams;

    public int count() {
        return this.teams.size();
    }

    public @NotNull Teams alive() {
        return new Teams(this.teams.stream()
                .filter(team -> team.players().alive().count() > 0)
                .collect(Collectors.toSet()));
    }

    public @NotNull Teams dead() {
        return new Teams(this.teams.stream()
                .filter(team -> team.players().alive().count() == 0)
                .collect(Collectors.toSet()));
    }

    public @NotNull List<Team> toList() {
        return new ArrayList<>(this.teams);
    }

    @Override
    public @NotNull Iterator<Team> iterator() {
        return this.teams.iterator();
    }
}
