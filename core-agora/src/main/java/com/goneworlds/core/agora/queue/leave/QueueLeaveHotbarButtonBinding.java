package com.goneworlds.core.agora.queue.leave;

import jakarta.inject.Qualifier;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;

/**
 * Created by Violetow9 on 11/01/2025
 */

@Qualifier
@Target({FIELD, PARAMETER, METHOD})
@Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface QueueLeaveHotbarButtonBinding {
}
