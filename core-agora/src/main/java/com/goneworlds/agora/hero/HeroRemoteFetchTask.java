package com.goneworlds.agora.hero;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroRemoteFetchTask implements PostLoadTask {
    private static final Logger LOGGER = LoggerFactory.getLogger(HeroRemoteFetchTask.class);

    private final HeroRepository heroRepository;
    private final HeroRemoteFetcher heroRemoteFetcher;

    @Inject
    public HeroRemoteFetchTask(HeroRepository heroRepository, HeroRemoteFetcher heroRemoteFetcher) {
        this.heroRepository = heroRepository;
        this.heroRemoteFetcher = heroRemoteFetcher;
    }

    @Override
    public void run() {
        LOGGER.info("Fetching heroes from remote source");

        this.heroRemoteFetcher.fetchHeroes().whenCompleteAsync((heroes, throwable) -> {
            if (throwable != null) {
                LOGGER.error("Failed to fetch heroes from remote source", throwable);
                return;
            }
            for (Hero hero : heroes) {
                LOGGER.info("Fetched hero: {}", hero);
                this.heroRepository.save(hero);
            }
        });
    }
}
