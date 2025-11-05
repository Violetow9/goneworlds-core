package com.goneworlds.core.daemon.resource;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.goneworlds.core.daemon.phase.running.world.GameWorldBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import com.google.inject.multibindings.ProvidesIntoSet;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.EnumMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 * Created by Violetow9 on 22/01/2025
 */

public class ResourceModule extends AbstractModule {
    private static final Logger LOGGER = LoggerFactory.getLogger(ResourceModule.class);

    @Override
    protected void configure() {
        bind(ResourcePercentageAssigner.class)
                .in(Singleton.class);
        bind(ResourcePositionMapper.class)
                .in(Singleton.class);
        bind(ResourceDropService.class)
                .in(Singleton.class);
        bind(ResourceBreakAnimationService.class)
                .in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                RunningBinding.class
        );
//        listenerMultibinder.addBinding()
//                .to(ResourceDropListener.class)
//                .in(Singleton.class);
        listenerMultibinder.addBinding()
                .to(ResourceBreakAnimationListener.class)
                .in(Singleton.class);

        bind(ResourceBreakAnimationSender.class).in(Singleton.class);
    }

    @Provides
    @Singleton
    public ResourceGenerationConfig provideResourceGenerationConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) {
        File configFile = new File(plugin.getDataFolder(), "resource.json");
        FileReader fileReader;
        try {
            fileReader = new FileReader(configFile);
        } catch (FileNotFoundException e) {
            LOGGER.error("Could not find file: {}", configFile.getAbsolutePath());
            throw new IllegalArgumentException("Could not find file: " + configFile.getAbsolutePath());
        }
        ResourceGenerationConfig config = gsonSerializationService.fromReader(fileReader, ResourceGenerationConfig.class);
        LOGGER.info("Loaded resource generation config: {}", config);
        return config;
    }

    @Provides
    @Singleton
    public ResourceGenerator provideResourceGenerator(
            ResourcePercentageAssigner percentageAssigner
    ) {
        return new RandomResourceGenerator(new Random(), percentageAssigner);
    }

    @Provides
    @Singleton
    public ResourceGeneration provideResourceGeneration(
            ResourceGenerator resourceGenerator,
            ResourceGenerationConfig resourceGenerationConfig
    ) {
        return resourceGenerator.generateResources(resourceGenerationConfig);
    }

    @Provides
    @Singleton
    public ResourceDropRepository provideResourceDropRepository() {
        Map<ResourceType, Set<ResourceDrop>> dropMap = new EnumMap<>(ResourceType.class);
        dropMap.put(ResourceType.IRON, Set.of(
                new ResourceDrop(new ItemStack(Material.IRON_INGOT), new ResourceDropRate(3, 12)),
                new ResourceDrop(new ItemStack(Material.GOLD_INGOT), new ResourceDropRate(0, 4)),
                new ResourceDrop(new ItemStack(Material.DIAMOND), new ResourceDropRate(0, 2)),
                new ResourceDrop(new ItemStack(Material.BOOK), new ResourceDropRate(0, 1))
        ));
        dropMap.put(ResourceType.GOLD, Set.of(
                new ResourceDrop(new ItemStack(Material.IRON_INGOT), new ResourceDropRate(0, 4)),
                new ResourceDrop(new ItemStack(Material.GOLD_INGOT), new ResourceDropRate(3, 12)),
                new ResourceDrop(new ItemStack(Material.DIAMOND), new ResourceDropRate(0, 2)),
                new ResourceDrop(new ItemStack(Material.BOOK), new ResourceDropRate(0, 1))
        ));
        dropMap.put(ResourceType.COPPER, Set.of(
                new ResourceDrop(new ItemStack(Material.IRON_INGOT), new ResourceDropRate(0, 4)),
                new ResourceDrop(new ItemStack(Material.GOLD_INGOT), new ResourceDropRate(0, 4)),
                new ResourceDrop(new ItemStack(Material.BOOK), new ResourceDropRate(0, 1)),
                new ResourceDrop(new ItemStack(Material.STRING), new ResourceDropRate(2, 4))
        ));
        dropMap.put(ResourceType.NETHER_GOLD, Set.of(
                new ResourceDrop(new ItemStack(Material.GOLD_INGOT), new ResourceDropRate(2, 8)),
                new ResourceDrop(new ItemStack(Material.BOOK), new ResourceDropRate(1, 2))
        ));
        dropMap.put(ResourceType.DIAMOND, Set.of(
                new ResourceDrop(new ItemStack(Material.IRON_INGOT), new ResourceDropRate(2, 8)),
                new ResourceDrop(new ItemStack(Material.GOLD_INGOT), new ResourceDropRate(2, 6)),
                new ResourceDrop(new ItemStack(Material.BOOK), new ResourceDropRate(0, 1)),
                new ResourceDrop(new ItemStack(Material.DIAMOND), new ResourceDropRate(3, 10))
        ));
        dropMap.put(ResourceType.AMETHYST, Set.of(
                new ResourceDrop(new ItemStack(Material.IRON_INGOT), new ResourceDropRate(4, 6)),
                new ResourceDrop(new ItemStack(Material.GOLD_INGOT), new ResourceDropRate(4, 6)),
                new ResourceDrop(new ItemStack(Material.BOOK), new ResourceDropRate(0, 2)),
                new ResourceDrop(new ItemStack(Material.DIAMOND), new ResourceDropRate(4, 6))
        ));
        dropMap.put(ResourceType.NETHERITE, Set.of(
                new ResourceDrop(new ItemStack(Material.GOLD_INGOT), new ResourceDropRate(4, 8)),
                new ResourceDrop(new ItemStack(Material.BOOK), new ResourceDropRate(0, 1)),
                new ResourceDrop(new ItemStack(Material.DIAMOND), new ResourceDropRate(5, 10)),
                new ResourceDrop(new ItemStack(Material.NETHERITE_INGOT), new ResourceDropRate(1, 2))
        ));
        dropMap.put(ResourceType.OBSIDIAN, Set.of(
                new ResourceDrop(new ItemStack(Material.BOOK), new ResourceDropRate(2, 3)),
                new ResourceDrop(new ItemStack(Material.DIAMOND), new ResourceDropRate(5, 10)),
                new ResourceDrop(new ItemStack(Material.NETHERITE_INGOT), new ResourceDropRate(0, 1))
        ));

        return new InMemoryResourceDropRepository(dropMap);
    }

    @Provides
    @Singleton
    public ResourceDropStrategy provideResourceDropStrategy() {
        return new RandomResourceDropStrategy(new Random());
    }

    @ProvidesIntoSet
    @Singleton
    public PostLoadTask provideResourceDropTask(
            @GameWorldBinding World world,
            ResourceGeneration resourceGeneration
    ) {
        return new ResourceGenerateTask(world, resourceGeneration);
    }
}
