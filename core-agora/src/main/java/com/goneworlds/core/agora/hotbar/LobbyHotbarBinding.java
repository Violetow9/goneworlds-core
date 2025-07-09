package com.goneworlds.core.agora.hotbar;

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
public @interface LobbyHotbarBinding {
    LobbyHotbar value();
}
