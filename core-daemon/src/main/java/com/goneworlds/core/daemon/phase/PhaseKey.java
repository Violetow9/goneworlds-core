package com.goneworlds.core.daemon.phase;

import com.google.inject.multibindings.MapKey;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * Created by Violetow9 on 6/18/25
 */

@MapKey
@Retention(RUNTIME)
@Target({METHOD})
public @interface PhaseKey {
    Phase value();
}
