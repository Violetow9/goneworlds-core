package com.goneworlds.core.bukkit.hotbar;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Created by Violetow9 on 7/8/25
 */

@NoArgsConstructor
@Setter
@Getter
public class HotbarOptions {
    private boolean allowItemInteraction = true;
    private int heldItemSlot = 0;
}
