package com.goneworlds.core.daemon.elimination;

import com.goneworlds.core.daemon.dropout.CompositeDropOutFilter;
import com.goneworlds.core.daemon.dropout.DropOutService;
import com.goneworlds.core.daemon.dropout.PickaxeDropOutFilter;
import com.goneworlds.core.daemon.eliminated.Eliminated;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

/**
 * Created by Violetow9 on 02/11/2024
 */

@Singleton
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

        elimination.eliminationExecutor().execute();

        for (EliminationObserver eliminationObserver : this.eliminationObservers) {
            eliminationObserver.onElimination(elimination);
        }
    }
}
