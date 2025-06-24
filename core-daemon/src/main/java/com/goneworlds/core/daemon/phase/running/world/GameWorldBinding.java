package com.goneworlds.core.daemon.phase.running.world;

import jakarta.inject.Qualifier;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;

/**
 * Created by Violetow9 on 23/06/2024
 */

@Qualifier
@Target({FIELD, PARAMETER, METHOD})
@Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface GameWorldBinding {
}
