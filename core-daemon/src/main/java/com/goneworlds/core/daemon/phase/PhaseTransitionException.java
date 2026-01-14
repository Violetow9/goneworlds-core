package com.goneworlds.core.daemon.phase;

/**
 * Exception thrown when a phase transition fails during execution.
 * This is different from IllegalPhaseTransitionException which is thrown
 * when the transition itself is invalid.
 */
public class PhaseTransitionException extends RuntimeException {

    public PhaseTransitionException(String message) {
        super(message);
    }

    public PhaseTransitionException(String message, Throwable cause) {
        super(message, cause);
    }
}

