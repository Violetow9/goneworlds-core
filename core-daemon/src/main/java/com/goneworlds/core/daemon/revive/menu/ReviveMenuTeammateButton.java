package com.goneworlds.core.daemon.revive.menu;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import com.goneworlds.core.bukkit.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.menu.MenuButtonClickHandler;
import com.goneworlds.core.bukkit.menu.MenuButtonItemProvider;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
public class ReviveMenuTeammateButton implements MenuButtonItemProvider, MenuButtonClickHandler {
    private static final String DEFAULT_TEXTURE = "ewogICJ0aW1lc3RhbXAiIDogMTczOTQwMjUzNDMxNywKICAicHJvZmlsZUlkIiA6ICIxZmM4ZDJiNDJjM2U0MDZkYmFhMGEzMDQ1MTY0NTk1YyIsCiAgInByb2ZpbGVOYW1lIiA6ICJuZW1lbmVtcyIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lZWQ1MDkyMmI1OThkMDcxYWNhMjhiZmQxYjg5Nzg3YjQ3YzgxN2ZhODA3ODY2YWM0YTI5ZGE1NGUxMmEwYTIwIgogICAgfQogIH0KfQ";
    private static final String DEFAULT_SIGNATURE = "IOVTXF2IhNy2eduXNTANNswh82ZgPBzUoluOlRFF5EqcGiqjKkYOxGnyLSwrt2utRYWOzWxyzAmUoZjVHLYOKD8hjcSeRSYLGPuUEulz66fCmcMMUai2yuH0SetjodgC3XjgWajoTqJIs5tQvmcEFyzhLFftpOfeV";

    private final ReviveMenuService reviveMenuService;
    private final ReviveArea reviveArea;
    private final GamePlayer initiator;
    private final GamePlayer teammate;

    @Override
    public void onClick(@NotNull MenuButtonClickContext context) {
        this.reviveMenuService.selectTeammate(this.reviveArea, this.initiator, this.teammate);
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack head = ItemStack.of(Material.PLAYER_HEAD);
        head.editMeta(SkullMeta.class, skullMeta -> {
            PlayerProfile profile = Bukkit.createProfile(this.teammate.id());
            profile.setProperty(new ProfileProperty("texture", DEFAULT_TEXTURE, DEFAULT_SIGNATURE));
            skullMeta.setPlayerProfile(profile);
            skullMeta.displayName(Component.text(this.teammate.name(), NamedTextColor.YELLOW));
        });
        return head;
    }
}
