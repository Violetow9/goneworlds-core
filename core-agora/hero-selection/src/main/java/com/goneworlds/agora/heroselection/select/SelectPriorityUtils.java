package com.goneworlds.agora.heroselection.select;

import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 on 28/06/2025
 */

@UtilityClass
public class SelectPriorityUtils {

    public static Optional<SelectPriority> getNextPriority(@NotNull Map<SelectPriority, ?> existingMap) {
        return Arrays.stream(SelectPriority.values())
                .filter(p -> !existingMap.containsKey(p))
                .findFirst();
    }
}
