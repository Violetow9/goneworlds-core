package com.goneworlds.core.bukkit.api.menu;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/25/25
 */

public class TestMenuModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(TestOpenHandler.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    public MenuAdapter provideMenuAdapter(TestOpenHandler testOpenHandler) {
        return MenuAdapter.of(
                MenuOptions.builder()
                        .rows(4)
                        .isCloseable(false)
                        .build(),
                player -> Component.text("Test Menu"),
                testOpenHandler
        );
    }

    public class TestOpenHandler implements MenuOpenHandler {
        @Override
        public void handleOpen(@NotNull Player player, @NotNull MenuButtons menuButtons) {

        }
    }

}
