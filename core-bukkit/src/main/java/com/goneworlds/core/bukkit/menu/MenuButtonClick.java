package com.goneworlds.core.bukkit.menu;

import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 14/04/2024
 */

public record MenuButtonClick(
        @NotNull ClickType clickType,
        @NotNull InventoryAction inventoryAction,
        @NotNull InventoryType.SlotType slotType,
        int slot,
        int rawSlot,
        int hotbarButton
) {

    public static @NotNull MenuButtonClick fromEvent(@NotNull InventoryClickEvent event) {
        return new MenuButtonClick(
                event.getClick(),
                event.getAction(),
                event.getSlotType(),
                event.getSlot(),
                event.getRawSlot(),
                event.getHotbarButton()
        );
    }

    public boolean isRightClick() {
        return clickType == ClickType.RIGHT || clickType == ClickType.SHIFT_RIGHT;
    }

    public boolean isLeftClick() {
        return clickType == ClickType.LEFT || clickType == ClickType.SHIFT_LEFT;
    }

    public boolean isShiftClick() {
        return clickType == ClickType.SHIFT_LEFT || clickType == ClickType.SHIFT_RIGHT;
    }

    public boolean isMouseClick() {
        return clickType == ClickType.LEFT || clickType == ClickType.SHIFT_LEFT || clickType == ClickType.RIGHT || clickType == ClickType.SHIFT_RIGHT;
    }

    public boolean isNumberKey() {
        return clickType == ClickType.NUMBER_KEY;
    }

    public boolean isDoubleClick() {
        return clickType == ClickType.DOUBLE_CLICK;
    }

    public boolean isDrop() {
        return clickType == ClickType.DROP;
    }

    public boolean isControlDrop() {
        return clickType == ClickType.CONTROL_DROP;
    }

    public boolean isCreative() {
        return clickType == ClickType.CREATIVE;
    }

    public boolean isSwapOffhand() {
        return clickType == ClickType.SWAP_OFFHAND;
    }

    public boolean isWindowBorder() {
        return clickType == ClickType.WINDOW_BORDER_LEFT || clickType == ClickType.WINDOW_BORDER_RIGHT;
    }

    public boolean isKeyboardClick() {
        return clickType == ClickType.UNKNOWN;
    }

    public boolean isUnknown() {
        return clickType == ClickType.UNKNOWN;
    }

    public boolean isPickup() {
        return inventoryAction == InventoryAction.PICKUP_ALL || inventoryAction == InventoryAction.PICKUP_SOME || inventoryAction == InventoryAction.PICKUP_HALF || inventoryAction == InventoryAction.PICKUP_ONE;
    }

    public boolean isPlace() {
        return inventoryAction == InventoryAction.PLACE_ALL || inventoryAction == InventoryAction.PLACE_SOME || inventoryAction == InventoryAction.PLACE_ONE;
    }

    public boolean isSwapWithCursor() {
        return inventoryAction == InventoryAction.SWAP_WITH_CURSOR;
    }

    public boolean isDropCursor() {
        return inventoryAction == InventoryAction.DROP_ALL_CURSOR || inventoryAction == InventoryAction.DROP_ONE_CURSOR;
    }

    public boolean isDropSlot() {
        return inventoryAction == InventoryAction.DROP_ALL_SLOT || inventoryAction == InventoryAction.DROP_ONE_SLOT;
    }

    public boolean isMoveToOtherInventory() {
        return inventoryAction == InventoryAction.MOVE_TO_OTHER_INVENTORY;
    }

    public boolean isHotbarSwap() {
        return inventoryAction == InventoryAction.HOTBAR_SWAP;
    }

    public boolean isCloneStack() {
        return inventoryAction == InventoryAction.CLONE_STACK;
    }

    public boolean isCollectToCursor() {
        return inventoryAction == InventoryAction.COLLECT_TO_CURSOR;
    }

    public boolean isUnknownAction() {
        return inventoryAction == InventoryAction.UNKNOWN;
    }

    public boolean isResultSlot() {
        return slotType == InventoryType.SlotType.RESULT;
    }

    public boolean isCraftingSlot() {
        return slotType == InventoryType.SlotType.CRAFTING;
    }

    public boolean isArmorSlot() {
        return slotType == InventoryType.SlotType.ARMOR;
    }

    public boolean isContainerSlot() {
        return slotType == InventoryType.SlotType.CONTAINER;
    }

    public boolean isQuickbarSlot() {
        return slotType == InventoryType.SlotType.QUICKBAR;
    }
}
