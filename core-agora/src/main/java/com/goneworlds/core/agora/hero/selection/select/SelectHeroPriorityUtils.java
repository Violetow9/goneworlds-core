package com.goneworlds.core.agora.hero.selection.select;

import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 on 28/06/2025
 */

@UtilityClass
public class SelectHeroPriorityUtils {

    public static Optional<SelectHeroPriority> getNextPriority(@NotNull Map<SelectHeroPriority, ?> existingMap) {
        return Arrays.stream(SelectHeroPriority.values())
                .filter(p -> !existingMap.containsKey(p))
                .findFirst();
    }
}
