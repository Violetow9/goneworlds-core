package com.goneworlds.core.agora.queue;

import com.goneworlds.core.agora.queue.leave.QueueLeaveHotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarAdapter;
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
    public void execute(@NotNull Player player, @NotNull Hotbar hotbar) {
        hotbar.set(0, this.queueLeaveHotbarButtonAdapter);
    }
}
