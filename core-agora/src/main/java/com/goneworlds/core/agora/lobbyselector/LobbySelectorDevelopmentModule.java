package com.goneworlds.core.agora.lobbyselector;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 10/01/2025
 */

public class LobbySelectorDevelopmentModule extends AbstractModule {
    
    @Provides
    @Singleton
    public LobbySelectorJoinStrategy provideLobbySelectorJoinStrategy() {
        return new LobbySelectorJoinStrategy() {
            @Override
            public @NotNull LobbySelectorJoinResult joinLobby(@NotNull UUID playerId, @NotNull String serverId) {
                return LobbySelectorJoinResult.LOBBY_NO_LONGER_EXISTS;
            }
        };
    }
}
