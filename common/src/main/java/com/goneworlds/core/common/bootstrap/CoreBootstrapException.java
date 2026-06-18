package com.goneworlds.core.common.bootstrap;

/**
 * Created by Violetow9 on 15/08/2024
 */

public class CoreBootstrapException extends RuntimeException {
    public CoreBootstrapException(String message) {
        super(message);
    }

    public CoreBootstrapException(Throwable cause) {
        super(cause);
    }

    public CoreBootstrapException(String message, Throwable cause) {
        super(message, cause);
    }

    public CoreBootstrapException() {
        super();
    }
}
