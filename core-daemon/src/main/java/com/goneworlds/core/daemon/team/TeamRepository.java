package com.goneworlds.core.daemon.team;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;

/**
 * Created by Violetow9 on 06/06/2024
 */

public interface TeamRepository {
    void saveAll(@NotNull Collection<Team> teams);

    @NotNull
    Collection<Team> findAll();
}
