package com.goneworlds.core.daemon.team;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

/**
 * Created by Violetow9 on 06/06/2024
 */

@Singleton
public class InMemoryTeamRepository implements TeamRepository {
    private final Set<Team> teams = new HashSet<>();

    @Override
    public void saveAll(@NotNull Collection<Team> teams) {
        this.teams.addAll(teams);
    }

    @Override
    public @NotNull Collection<Team> findAll() {
        return this.teams;
    }
}
