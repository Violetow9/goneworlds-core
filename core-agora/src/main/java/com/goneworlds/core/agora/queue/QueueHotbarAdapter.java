package com.goneworlds.core.agora.queue;

import com.goneworlds.core.agora.queue.leave.QueueLeaveHotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.HashMapHotbarContents;
import com.goneworlds.core.bukkit.hotbar.HotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.HotbarButton;
import com.goneworlds.core.bukkit.hotbar.HotbarOptions;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/9/25
 */

public class QueueHotbarAdapter implements HotbarAdapter {
    private final QueueLeaveHotbarButtonAdapter queueLeaveHotbarButtonAdapter;

    @Inject
    public QueueHotbarAdapter(
            QueueLeaveHotbarButtonAdapter queueLeaveHotbarButtonAdapter
    ) {
        this.queueLeaveHotbarButtonAdapter = queueLeaveHotbarButtonAdapter;
    }

    @Override
    public void execute(@NotNull Player player, @NotNull HotbarOptions options, @NotNull HashMapHotbarContents contents) {
        options.setHeldItemSlot(0);
        options.setAllowItemInteraction(false);

        contents.set(0, HotbarButton.of(player, this.queueLeaveHotbarButtonAdapter));
    }
}
