package com.goneworlds.core.daemon.revive;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.eliminated.EliminatedService;
import com.goneworlds.core.daemon.revive.area.ReviveAreaModule;
import com.goneworlds.core.daemon.revive.display.ReviveDisplayModule;
import com.goneworlds.core.daemon.revive.eligibility.AliveReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.eligibility.CompositeReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.eligibility.OnlineReviveEligibilityChecker;
import com.goneworlds.core.daemon.revive.eligibility.ReviveEligibilityChecker;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;

/**
 * Created by Violetow9 on 2/5/25
 */

public class ReviveModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new ReviveAreaModule());
        install(new ReviveDisplayModule());
    }

    @Provides
    @Singleton
    public ReviveConfig provideReviveConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws FileNotFoundException {
        File file = new File(plugin.getDataFolder(), "revive.json");
        FileReader fileReader = new FileReader(file);
        return gsonSerializationService.fromReader(fileReader, ReviveConfig.class);
    }

    @Provides
    @Singleton
    public ReviveEligibilityChecker provideReviveEligibilityChecker(
            PlayerAdapter playerAdapter,
            EliminatedService eliminatedService
    ) {
        return new CompositeReviveEligibilityChecker(List.of(
                new OnlineReviveEligibilityChecker(playerAdapter),
                new AliveReviveEligibilityChecker(eliminatedService)
        ));
    }
}
