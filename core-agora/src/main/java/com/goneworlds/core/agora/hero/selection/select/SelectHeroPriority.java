package com.goneworlds.core.agora.hero.selection.select;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Created by Violetow9 on 27/06/2025
 */

@RequiredArgsConstructor
@Getter
public enum SelectHeroPriority {
    PRIMARY(1),
    SECONDARY(2),
    TERTIARY(3);
    
    private final int column;
}
