package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.kit.KitDistributionService;
import com.goneworlds.core.daemon.passive.PassiveService;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.player.position.GamePlayerPosition;
import com.goneworlds.core.daemon.player.position.GamePlayerPositionProvider;
import com.goneworlds.core.daemon.revive.area.scan.ReviveAreaScanResult;
import com.goneworlds.core.daemon.revive.area.scan.ReviveAreaScanner;
import com.goneworlds.core.daemon.revive.eligibility.ReviveEligibilityChecker;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Violetow9 on 2/18/25
 */

@Singleton
public class ReviveProgressionTask implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(ReviveProgressionTask.class);

    private final PlayerAdapter playerAdapter;
    private final GamePlayerPositionProvider gamePlayerPositionProvider;
    private final ReviveConfig reviveConfig;
    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveEligibilityChecker reviveEligibilityChecker;
    private final ReviveAreaScanner reviveAreaScanner;
    private final EliminatedService eliminatedService;
    private final RevivedPlayerRepository revivedPlayerRepository;
    private final KitDistributionService kitDistributionService;
    private final PassiveService passiveService;

    @Inject
    public ReviveProgressionTask(
            PlayerAdapter playerAdapter,
            GamePlayerPositionProvider gamePlayerPositionProvider,
            ReviveConfig reviveConfig,
            ReviveEntryRepository reviveEntryRepository,
            ReviveEligibilityChecker reviveEligibilityChecker,
            ReviveAreaScanner reviveAreaScanner,
            EliminatedService eliminatedService,
            RevivedPlayerRepository revivedPlayerRepository,
            KitDistributionService kitDistributionService,
            PassiveService passiveService
    ) {
        this.playerAdapter = playerAdapter;
        this.gamePlayerPositionProvider = gamePlayerPositionProvider;
        this.reviveConfig = reviveConfig;
        this.reviveEntryRepository = reviveEntryRepository;
        this.reviveEligibilityChecker = reviveEligibilityChecker;
        this.reviveAreaScanner = reviveAreaScanner;
        this.eliminatedService = eliminatedService;
        this.revivedPlayerRepository = revivedPlayerRepository;
        this.kitDistributionService = kitDistributionService;
        this.passiveService = passiveService;
    }

    @Override
    public void run() {
        for (ReviveEntry reviveEntry : new ArrayList<>(this.reviveEntryRepository.getAll())) {
            GamePlayer initiator = reviveEntry.initiator();
            if (!this.reviveEligibilityChecker.canRevive(initiator)) {
                this.reviveEntryRepository.remove(initiator.id());
                continue;
            }
            GamePlayerPosition position = this.gamePlayerPositionProvider.getPosition(initiator).orElse(null);
            if (position == null) {
                LOGGER.warn("Could not find valid position for player {}", initiator.name());
                continue;
            }

            Player player = this.playerAdapter.fromUuid(initiator.id()).orElse(null);
            if (player == null) {
                this.reviveEntryRepository.remove(initiator.id());
                continue;
            }

            ReviveAreaScanResult scanResult = reviveEntry.area().scan(this.reviveAreaScanner);
            if (!scanResult.contains(player.getUniqueId())) {
                reviveEntry.progression().status(ReviveProgressionStatus.DECREMENTING);

                if (reviveEntry.progression().decrementAndGet() == 0) {
                    LOGGER.info("Revive entry for {} has expired", initiator.id());
                    this.reviveEntryRepository.remove(initiator.id());
                }
                continue;
            }

            reviveEntry.progression().status(ReviveProgressionStatus.INCREMENTING);
            boolean shouldRevive = reviveEntry.progression().incrementAndGet() == this.reviveConfig.requiredTicksToRevive();
            if (shouldRevive) {
                ReviveExecutor reviveExecutor = new CompositeReviveExecutor(List.of(
                        new PrepareTargetReviveExecutor(this.playerAdapter, this.eliminatedService),
                        new HealTargetReviveExecutor(this.playerAdapter),
                        new EquipTargetReviveExecutor(this.playerAdapter, this.kitDistributionService, this.passiveService),
                        new TeleportTargetReviveExecutor(this.playerAdapter, this.revivedPlayerRepository),
                        new EffectTargetReviveExecutor(this.playerAdapter)
                ));
                reviveExecutor.revive(reviveEntry);
                this.reviveEntryRepository.remove(initiator.id());
            }
        }
    }
}
