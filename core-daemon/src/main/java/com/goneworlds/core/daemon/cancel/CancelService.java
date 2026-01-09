package com.goneworlds.core.daemon.cancel;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 05/01/2025
 */

@Singleton
public class CancelService {
    private static final Logger LOGGER = LoggerFactory.getLogger(CancelService.class);

    private final Plugin plugin;

    @Inject
    public CancelService(Plugin plugin) {
        this.plugin = plugin;
    }

    public void cancelGame(@NotNull CancelReason reason) {
        LOGGER.info("Cancelling game with reason: {}", reason);

        this.plugin.getServer().broadcast(text("The game has been cancelled due to", NamedTextColor.WHITE)
                .appendSpace()
                .append(text(reason.name(), NamedTextColor.RED))
        );
        this.plugin.getServer().getPluginManager().callEvent(new CancelEvent(reason));
    }
}
