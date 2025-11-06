package com.goneworlds.core.agora.hero;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 06/01/2025
 */

public interface HeroRemoteFetcher {
    @NotNull CompletableFuture<List<Hero>> fetchHeroes();
}
