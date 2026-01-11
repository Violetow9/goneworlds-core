package com.goneworlds.core.daemon.phase;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Set;

/**
 * Created by Violetow9 on 11/01/2026
 */

@Singleton
public class PhaseTransitionValidator {

    private static final Map<Phase, Set<Phase>> VALID_TRANSITIONS = Map.of(
            Phase.IDLING, Set.of(Phase.WAITING),
            Phase.WAITING, Set.of(Phase.STARTING, Phase.TERMINATED),
            Phase.STARTING, Set.of(Phase.RUNNING, Phase.TERMINATED),
            Phase.RUNNING, Set.of(Phase.ENDING, Phase.TERMINATED),
            Phase.ENDING, Set.of(Phase.TERMINATED),
            Phase.TERMINATED, Set.of()
    );

    public boolean isValidTransition(@Nullable Phase from, @NotNull Phase to) {
        // Initial phase transition (from null) is always valid
        if (from == null) {
            return true;
        }

        Set<Phase> allowedTransitions = VALID_TRANSITIONS.get(from);
        if (allowedTransitions == null) {
            return false;
        }

        return allowedTransitions.contains(to);
    }

    public void validateTransition(@Nullable Phase from, @NotNull Phase to) {
        if (!isValidTransition(from, to)) {
            throw new IllegalArgumentException("Invalid phase transition from " + from + " to " + to);
        }
    }

    public @NotNull Set<Phase> getValidTransitions(@NotNull Phase phase) {
        return Set.copyOf(VALID_TRANSITIONS.getOrDefault(phase, Set.of()));
    }

    public boolean isTerminalPhase(@NotNull Phase phase) {
        Set<Phase> transitions = VALID_TRANSITIONS.get(phase);
        return transitions != null && transitions.isEmpty();
    }
}
