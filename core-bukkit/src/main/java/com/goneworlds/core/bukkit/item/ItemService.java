package com.goneworlds.core.bukkit.item;

import com.goneworlds.core.common.translation.Language;
import com.goneworlds.core.common.translation.Translatable;
import com.goneworlds.core.common.translation.TranslationService;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

import java.util.function.UnaryOperator;

/**
 * Created by Violetow9 on 12/16/24
 */

public class ItemService {
    private final TranslationService translationService;

    @Inject
    public ItemService(TranslationService translationService) {
        this.translationService = translationService;
    }

    public @NotNull ItemBuilder newItemBuilder() {
        return new BasicItemBuilder();
    }

    public @NotNull TranslatableItemBuilder newTranslatableItemBuilder(
            @NotNull Translatable translatable,
            @NotNull UnaryOperator<Component> translator,
            @NotNull Language language
    ) {
        return new TranslatableItemBuilder(
                newItemBuilder(),
                this.translationService,
                translatable,
                translator,
                language
        );
    }
}
