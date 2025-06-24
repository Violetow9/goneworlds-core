package com.goneworlds.core.daemon.phase.running.elimination;

import com.goneworlds.core.daemon.phase.running.dropout.CompositeDropOutFilter;
import com.goneworlds.core.daemon.phase.running.dropout.DropOutService;
import com.goneworlds.core.daemon.phase.running.dropout.PickaxeDropOutFilter;
import com.goneworlds.core.daemon.phase.running.eliminated.Eliminated;
import com.goneworlds.core.daemon.phase.running.eliminated.EliminatedService;
import com.google.inject.Inject;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

/**
 * Created by Violetow9 on 02/11/2024
 */

public class EliminationService {
    private final Plugin plugin;
    private final DropOutService dropOutService;
    private final EliminatedService eliminatedService;
    private final Set<EliminationObserver> eliminationObservers;

    @Inject
    public EliminationService(
            Plugin plugin,
            DropOutService dropOutService,
            EliminatedService eliminatedService,
            Set<EliminationObserver> eliminationObservers
    ) {
        this.plugin = plugin;
        this.dropOutService = dropOutService;
        this.eliminatedService = eliminatedService;
        this.eliminationObservers = eliminationObservers;
    }

    public void eliminate(@NotNull Elimination elimination) {
        elimination.eliminationExecutor().execute();

        this.dropOutService.dropOut(
                elimination.dropOut(),
                new CompositeDropOutFilter(List.of(
                        new PickaxeDropOutFilter(this.plugin)
                ))
        );

        Eliminated eliminated = new Eliminated(
                elimination.player().id(),
                System.currentTimeMillis(),
                elimination.reason()
        );
        this.eliminatedService.saveEliminated(eliminated);

        for (EliminationObserver eliminationObserver : this.eliminationObservers) {
            eliminationObserver.onElimination(elimination);
        }
    }
}
