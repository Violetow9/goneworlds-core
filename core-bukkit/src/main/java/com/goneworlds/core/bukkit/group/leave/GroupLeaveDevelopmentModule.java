package com.goneworlds.core.bukkit.group.leave;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 27/01/2025
 */

public class GroupLeaveDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public GroupLeaveStrategy provideGroupLeaveStrategy() {
        return new GroupLeaveStrategy() {
            @Override
            public @NotNull GroupLeaveResult leave(@NotNull UUID senderId) {
                return GroupLeaveResult.SUCCESS;
            }
        };
    }
}
