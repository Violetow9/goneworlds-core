package com.goneworlds.agora.heroselection;

import com.goneworlds.agora.hero.Hero;
import com.goneworlds.agora.heroselection.select.SelectPriority;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/30/25
 */

public record SelectedHero(
        @NotNull Hero hero,
        @NotNull SelectPriority priority
) {
}
