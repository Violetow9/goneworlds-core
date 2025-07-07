package com.goneworlds.core.agora.heroselection.join;

/**
 * Created by Violetow9 on 04/07/2025
 */

public class HeroSelectionJoinNotLeaderException extends IllegalArgumentException {

    public HeroSelectionJoinNotLeaderException() {
        super("You must be the leader of the hero selection to join.");
    }
}
