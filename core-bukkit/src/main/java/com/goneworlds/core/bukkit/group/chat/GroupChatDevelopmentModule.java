package com.goneworlds.core.bukkit.group.chat;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class GroupChatDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public GroupChatStrategy provideGroupChatStrategy() {
        return new GroupChatStrategy() {
            @Override
            public @NotNull GroupChatResult playerChat(@NotNull UUID senderId, @NotNull String message) {
                return GroupChatResult.SUCCESS;
            }
        };
    }
}
