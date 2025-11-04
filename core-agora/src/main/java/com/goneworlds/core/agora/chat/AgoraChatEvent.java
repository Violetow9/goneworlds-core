package com.goneworlds.core.agora.chat;

import com.goneworlds.core.bukkit.chat.Chat;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/4/25
 */

@RequiredArgsConstructor
@Getter
public class AgoraChatEvent extends Event {
    private static final HandlerList HANDLER_LIST = new HandlerList();

    private final Chat chat;

    public static HandlerList getHandlerList() {
        return HANDLER_LIST;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLER_LIST;
    }
}
