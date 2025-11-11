package com.goneworlds.core.bukkit.item;

import com.goneworlds.core.bukkit.translation.Language;
import com.goneworlds.core.bukkit.translation.Translatable;
import com.goneworlds.core.bukkit.translation.TranslationService;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

import java.util.function.UnaryOperator;

/**
 * Created by Violetow9 on 12/16/24
 */

public class TranslatableItemBuilder extends ItemBuilderDecorator {
    private final TranslationService translationService;
    private final Translatable translatable;
    private final UnaryOperator<Component> translator;
    private final Language language;

    public TranslatableItemBuilder(ItemBuilder itemBuilder, TranslationService translationService,
                                   Translatable translatable, UnaryOperator<Component> translator,
                                   Language language) {
        super(itemBuilder);
        this.translationService = translationService;
        this.translatable = translatable;
        this.translator = translator;
        this.language = language;
    }

    @Override
    public @NotNull Item build() {
        Component translatedComponent = this.translationService.translateComponent(this.translatable, this.language);
        Component name = translatedComponent;
        if (this.translator != null) {
            name = this.translator.apply(translatedComponent);
        }

        Item delegateItem = super.build();
        return new Item(delegateItem.material(), delegateItem.amount(), name);
    }
}
