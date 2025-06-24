package com.goneworlds.core.bukkit;

import com.goneworlds.core.bukkit.group.GroupDevelopmentModule;
import com.goneworlds.core.common.CoreDevelopmentModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class CoreBukkitDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        // Common modules
        install(new CoreDevelopmentModule());

        // Bukkit modules
        install(new GroupDevelopmentModule());
    }
}
