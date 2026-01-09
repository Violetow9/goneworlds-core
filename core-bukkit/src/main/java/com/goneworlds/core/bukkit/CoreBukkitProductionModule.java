package com.goneworlds.core.bukkit;

import com.goneworlds.core.bukkit.friend.FriendProductionModule;
import com.goneworlds.core.common.CoreCommonProductionModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 08/01/2026
 */

public class CoreBukkitProductionModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new CoreCommonProductionModule());

        install(new FriendProductionModule());
    }
}
