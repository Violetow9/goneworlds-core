package com.goneworlds.core.agora.chat;

import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class ChatDevelopmentModule extends AbstractModule {

    @Provides
    @Singleton
    public ChatStrategy provideChatStrategy(ChatSender chatSender) {
        return new ChatStrategy() {
            @Override
            public @NotNull CompletableFuture<Void> playerChat(@NotNull Chat chat) {
                chatSender.sendChat(chat);
                return CompletableFuture.completedFuture(null);
            }
        };
    }
}
