package com.goneworlds.core.common.translation;

import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.Inject;

import java.util.Map;

/**
 * Created by Violetow9 on 10/06/2024
 */

public class TranslationLoaderPostLoadTask implements PostLoadTask {
    private final TranslationRepository translationRepository;
    private final TranslationCache translationCache;

    @Inject
    public TranslationLoaderPostLoadTask(TranslationRepository translationRepository,
                                         TranslationCache translationCache) {
        this.translationRepository = translationRepository;
        this.translationCache = translationCache;
    }

    @Override
    public void run() {
        this.translationRepository.translations().thenAccept(translations -> {
            for (Map.Entry<String, Map<Language, String>> entry : translations.entrySet()) {
                String messageKey = entry.getKey();
                Map<Language, String> translationMap = entry.getValue();

                this.translationCache.add(messageKey, translationMap);
            }
        });
    }
}
