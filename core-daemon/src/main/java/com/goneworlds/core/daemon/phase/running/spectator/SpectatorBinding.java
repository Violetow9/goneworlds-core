package com.goneworlds.core.daemon.phase.running.spectator;

import com.google.inject.BindingAnnotation;

import java.lang.annotation.Retention;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Created by Violetow9 on 25/08/2024
 */

@BindingAnnotation
@Retention(RUNTIME)
public @interface SpectatorBinding {
}
