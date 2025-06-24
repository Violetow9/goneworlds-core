package com.goneworlds.core.common.serialization;

import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

/**
 * Created by Violetow9 on 21/06/2024
 */

public interface GsonSerializer {
    @NotNull
    Type getType();
}
