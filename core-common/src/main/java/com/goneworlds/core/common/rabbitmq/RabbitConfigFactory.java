package com.goneworlds.core.common.rabbitmq;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 16/01/2025
 */

public interface RabbitConfigFactory {
    @NotNull RabbitConfig createConfig();
}
