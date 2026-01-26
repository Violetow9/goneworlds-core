package com.goneworlds.core.daemon.elimination;

import com.goneworlds.core.daemon.dropout.DropOutService;
import com.goneworlds.core.daemon.eliminated.Eliminated;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Set;

/**
 * Created by Violetow9 on 02/11/2024
 */

@Singleton
public class EliminationService {
    private static final Logger LOGGER = LoggerFactory.getLogger(EliminationService.class);

    private final DropOutService dropOutService;
    private final EliminatedService eliminatedService;
    private final Set<EliminationObserver> eliminationObservers;

    @Inject
    public EliminationService(
            DropOutService dropOutService,
            EliminatedService eliminatedService,
            Set<EliminationObserver> eliminationObservers
    ) {
        this.dropOutService = dropOutService;
        this.eliminatedService = eliminatedService;
        this.eliminationObservers = eliminationObservers;
    }

    public void eliminate(@NotNull Elimination elimination) {
        LOGGER.info("Eliminating player {} for reason {}", elimination.player().id(), elimination.reason());
        this.dropOutService.dropOut(elimination.dropOut());

        Eliminated eliminated = new Eliminated(
                elimination.player().id(),
                System.currentTimeMillis(),
                elimination.reason()
        );
        this.eliminatedService.saveEliminated(eliminated);

        elimination.eliminationExecutor().execute();

        for (EliminationObserver eliminationObserver : this.eliminationObservers) {
            LOGGER.info("Notifying elimination observer {} for player {}", eliminationObserver.getClass().getSimpleName(), elimination.player().id());
            eliminationObserver.onElimination(elimination);
        }
    }
}
