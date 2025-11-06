package com.goneworlds.core.agora.lobbyselector;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Optional;

/**
 * Created by Violetow9 on 12/5/24
 */

public interface LobbySelectorRepository {
    @NotNull Collection<LobbySelectorEntry> findAll();

    @NotNull Optional<LobbySelectorEntry> findById(@NotNull String serverId);

    void save(@NotNull LobbySelectorEntry lobbySelectorEntry);

    void deleteById(@NotNull String serverId);

    void update(@NotNull LobbySelectorEntry lobbySelectorEntry);
}
