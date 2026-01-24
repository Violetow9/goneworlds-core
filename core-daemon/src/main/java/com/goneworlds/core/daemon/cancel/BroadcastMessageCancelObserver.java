package com.goneworlds.core.daemon.cancel;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

@Singleton
public class BroadcastMessageCancelObserver implements CancelObserver {
    private final Plugin plugin;

    @Inject
    public BroadcastMessageCancelObserver(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void onCancel(@NotNull CancelCause cause) {
        this.plugin.getServer().sendMessage(text("The game has been cancelled due to", NamedTextColor.WHITE)
                .appendSpace()
                .append(text(cause.name(), NamedTextColor.RED))
        );
    }
}
