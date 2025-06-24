package com.goneworlds.core.common.bootstrap;

/**
 * Created by Violetow9 on 15/08/2024
 */

public interface CoreBootstrapper {
    void start() throws CoreBootstrapException;

    void stop();
}
