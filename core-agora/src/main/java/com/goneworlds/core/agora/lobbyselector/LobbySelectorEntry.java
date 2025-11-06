package com.goneworlds.core.agora.lobbyselector;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Created by Violetow9 on 12/5/24
 */

@AllArgsConstructor
@Getter
@Setter
public class LobbySelectorEntry {
    private final String serverId;
    private final String serverName;
    private final int maxPlayerCount;
    private int playerCount;
}
