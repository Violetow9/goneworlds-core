package com.goneworlds.agora.tablist;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Created by Violetow9 on 11/01/2026
 */

@Singleton
public class TablistRolePopulateTask implements PostLoadTask {
    private static final Logger LOGGER = LoggerFactory.getLogger(TablistRolePopulateTask.class);

    private final TablistService tablistService;

    @Inject
    public TablistRolePopulateTask(TablistService tablistService) {
        this.tablistService = tablistService;
    }

    @Override
    public void run() {
        for (TablistRole tablistRole : TablistRole.values()) {
            this.tablistService.createOrUpdateTeam(tablistRole);
        }
        LOGGER.info("Initialized {} tablist teams.", TablistRole.values().length);
    }
}
