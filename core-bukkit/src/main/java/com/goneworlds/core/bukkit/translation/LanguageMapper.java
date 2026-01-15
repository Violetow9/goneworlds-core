package com.goneworlds.core.bukkit.translation;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 (Paquito) on 07/04/2024
 */

@Singleton
public class LanguageMapper {
    private static final Map<Language, com.goneworlds.proto.astraeus.translation.Language> languageToProtoMap = Map.of(
            Language.FRENCH, com.goneworlds.proto.astraeus.translation.Language.LANGUAGE_FR,
            Language.ENGLISH, com.goneworlds.proto.astraeus.translation.Language.LANGUAGE_EN,
            Language.GERMAN, com.goneworlds.proto.astraeus.translation.Language.LANGUAGE_DE,
            Language.SPANISH, com.goneworlds.proto.astraeus.translation.Language.LANGUAGE_ES
    );

    public Optional<Language> fromProtoLanguage(
            @NotNull com.goneworlds.proto.astraeus.translation.Language language
    ) {
        return languageToProtoMap.entrySet().stream()
                .filter(entry -> entry.getValue().equals(language))
                .map(Map.Entry::getKey)
                .findFirst();
    }
}
