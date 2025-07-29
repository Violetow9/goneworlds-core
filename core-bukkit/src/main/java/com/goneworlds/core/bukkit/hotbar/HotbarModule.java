package com.goneworlds.core.bukkit.hotbar;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 (Paquito) on 5/6/24
 */

public class HotbarModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HotbarContentsRepository.class).to(InMemoryHotbarContentsRepository.class).in(Singleton.class);
        bind(HotbarService.class).to(DefaultHotbarService.class).in(Singleton.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerMultibinder.addBinding().to(HotbarEventListener.class).in(Singleton.class);
    }

    @Provides
    @Singleton
    public HotbarButton firstTestButton(HotbarService hotbarService) {

    }

    @Provides
    @Singleton
    public HotbarContentsAdapter testContentsAdapter() {
        return new CompositeHotbarContentsAdapter(List.of(
                new GlassHotbarContentsAdapter(),
                new HotbarContentsAdapter() {

                    @Override
                    public void giveHotbar(@NotNull Player player, @NotNull HotbarContents contents) {
                        player.sendMessage("Giving hotbar contents to " + player.getName());
                        contents.set(0, HotbarButton.of(new ItemStack(Material.DIAMOND_SWORD), ));
                    }
                }
        ))
    }

    @Provides
    @Singleton
    public Hotbar testHotbar(HotbarService hotbarService) {
        return hotbarService.create()
                .heldItemSlot(0)
                .allowItemInteraction(true)
                .build();
    }
}
