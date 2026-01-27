package com.goneworlds.core.daemon.world;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum WorldType {
    LOBBY("lobby_world"),
    GAME("game_world");

    private final String worldName;
}