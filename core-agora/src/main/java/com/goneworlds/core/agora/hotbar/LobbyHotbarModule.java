package com.goneworlds.core.agora.hotbar;

import com.goneworlds.core.bukkit.hotbar.HotbarAdapter;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.MapBinder;

/**
 * Created by Violetow9 on 7/9/25
 */

public class LobbyHotbarModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder.newMapBinder(
                binder(),
                LobbyHotbar.class,
                HotbarAdapter.class,
                LobbyHotbarBinding.class
        );
    }
}
