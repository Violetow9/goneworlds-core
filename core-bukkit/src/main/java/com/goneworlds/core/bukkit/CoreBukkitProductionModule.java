package com.goneworlds.core.bukkit;

import com.goneworlds.core.bukkit.group.GroupProductionModule;
import com.goneworlds.core.common.CoreProductionModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class CoreBukkitProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        // Common modules
        install(new CoreProductionModule());

        // Bukkit modules
        install(new GroupProductionModule());
    }
}
