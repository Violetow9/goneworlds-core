package com.goneworlds.core.common.rabbitmq.publisher;

import jakarta.inject.Qualifier;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;

@Qualifier
@Target({FIELD, PARAMETER, METHOD})
@Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface RabbitPublisherBinding {
}
