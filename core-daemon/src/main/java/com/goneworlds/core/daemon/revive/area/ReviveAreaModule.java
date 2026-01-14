package com.goneworlds.core.daemon.revive.area;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.running.world.GameWorldBinding;
import com.goneworlds.core.daemon.revive.area.scan.ReviveAreaScanModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.BoundingBox;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by Violetow9 on 2/18/25
 */

public class ReviveAreaModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new ReviveAreaScanModule());

        Multibinder.newSetBinder(binder(), ReviveAreaEnterObserver.class);
        Multibinder.newSetBinder(binder(), ReviveAreaLeaveObserver.class);
    }

    @Provides
    @Singleton
    public ReviveAreaConfig provideReviveAreaConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws IOException {
        File file = new File(plugin.getDataFolder() + File.separator + "revive", "area.json");
        try (FileReader fileReader = new FileReader(file)) {
            return gsonSerializationService.fromReader(fileReader, ReviveAreaConfig.class);
        }
    }

    @Provides
    @Singleton
    public ReviveAreas provideReviveAreas(
            @GameWorldBinding World world,
            ReviveAreaConfig reviveAreaConfig
    ) {
        List<ReviveArea> areaList = reviveAreaConfig.areas().stream()
                .map(areaConfig -> new BoundingBoxReviveArea(
                        world,
                        BoundingBox.of(
                                areaConfig.lowerBound().toLocation(world),
                                areaConfig.upperBound().toLocation(world)
                        )
                ))
                .collect(Collectors.toList());
        return new ReviveAreas(areaList);

    }
}
