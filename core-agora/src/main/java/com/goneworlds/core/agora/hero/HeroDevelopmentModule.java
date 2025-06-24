package com.goneworlds.core.agora.hero;

import com.goneworlds.core.agora.hero.selection.HeroSelectionDevelopmentModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new HeroSelectionDevelopmentModule());
    }

    @Provides
    @Singleton
    public HeroRemoteFetcher provideHeroRemoteFetcher() {
        return new HeroRemoteFetcher() {
            @Override
            public @NotNull CompletableFuture<List<Hero>> fetchHeroes() {
                return CompletableFuture.supplyAsync(() -> List.of(
                        new Hero(UUID.randomUUID().toString(), "Steve", new ItemStack(Material.DIAMOND_CHESTPLATE)),
                        new Hero(UUID.randomUUID().toString(), "Herobrine", new ItemStack(Material.IRON_CHESTPLATE)),
                        new Hero(UUID.randomUUID().toString(), "Notch", new ItemStack(Material.GOLDEN_CHESTPLATE))
                ));
            }
        };
    }
}
