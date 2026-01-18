package com.goneworlds.core.bukkit.translation;

import com.goneworlds.proto.astraeus.translation.Translation;
import com.goneworlds.proto.astraeus.translation.message.ListRequest;
import com.goneworlds.proto.astraeus.translation.message.ListResponse;
import com.goneworlds.proto.astraeus.translation.message.Message;
import com.goneworlds.proto.astraeus.translation.message.MessageServiceGrpc;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 10/06/2024
 */

@Singleton
public class AstraeusTranslationRepository implements TranslationRepository {
    private final MessageServiceGrpc.MessageServiceBlockingStub messageServiceGrpc;
    private final LanguageMapper languageMapper;

    @Inject
    public AstraeusTranslationRepository(
            MessageServiceGrpc.MessageServiceBlockingStub messageServiceGrpc,
            LanguageMapper languageMapper
    ) {
        this.messageServiceGrpc = messageServiceGrpc;
        this.languageMapper = languageMapper;
    }

    @Override
    public @NotNull CompletableFuture<Map<String, Map<Language, String>>> translations() {
        return CompletableFuture.supplyAsync(() -> {
            ListRequest request = ListRequest.newBuilder().build();
            ListResponse response = this.messageServiceGrpc.list(request);

            Map<String, Map<Language, String>> messages = new HashMap<>();

            for (Message message : response.getMessagesList()) {
                String messageKey = message.getKey();
                List<Translation> translations = message.getTranslationsList();

                Map<Language, String> translationMap = new EnumMap<>(Language.class);
                for (Translation translation : translations) {
                    Language language = this.languageMapper.fromProtoLanguage(translation.getLanguage()).orElseThrow(() -> new IllegalArgumentException("Could not map language"));
                    translationMap.put(language, translation.getValue());
                }

                messages.put(messageKey, translationMap);
            }

            return messages;
        });
    }
}
