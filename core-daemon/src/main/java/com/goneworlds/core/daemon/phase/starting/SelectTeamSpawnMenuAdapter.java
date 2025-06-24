package com.goneworlds.core.daemon.phase.starting;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuAdapter;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class SelectTeamSpawnMenuAdapter implements MenuAdapter {
    private static final Material[] WOOL_MATERIALS = new Material[]{
            Material.WHITE_WOOL,
            Material.ORANGE_WOOL,
            Material.MAGENTA_WOOL,
            Material.LIGHT_BLUE_WOOL,
            Material.YELLOW_WOOL,
            Material.LIME_WOOL,
            Material.PINK_WOOL,
            Material.GRAY_WOOL,
            Material.LIGHT_GRAY_WOOL,
            Material.CYAN_WOOL,
            Material.PURPLE_WOOL,
            Material.BLUE_WOOL,
            Material.BROWN_WOOL,
            Material.GREEN_WOOL,
            Material.RED_WOOL,
            Material.BLACK_WOOL
    };

    /*
    private final TaskService taskService;
    private final MenuService menuService;
    private final GameMap gameMap;
    private final TeamSpawnRepository teamSpawnRepository;
    private final Team team;

    @Inject
    public SelectTeamSpawnMenuAdapter(
            TaskService taskService,
            MenuService menuService,
            GameMap gameMap,
            TeamSpawnRepository teamSpawnRepository,
            Team team
    ) {
        this.taskService = taskService;
        this.menuService = menuService;
        this.gameMap = gameMap;
        this.teamSpawnRepository = teamSpawnRepository;
        this.team = team;
    }

     */

    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return Component.text("Select your team spawn", NamedTextColor.GOLD);
    }

    @Override
    public void onClose(@NotNull Player player) {
        /*
        this.taskService.newSyncTask(() ->
                this.menuService.openMenu(
                        player,
                        new SelectTeamSpawnMenuAdapter(
                                this.taskService,
                                this.menuService,
                                this.gameMap,
                                this.teamSpawnRepository,
                                this.team
                        )
                )
        ).execute();

         */
    }

    @Override
    public void onOpen(@NotNull Player player, @NotNull Menu menu) {
        /*
        int i = 0;
        for (MapPosition spawn : this.gameMap.spawns()) {
            int finalI = i;
            menu.add(MenuButton.of(() -> {
                ItemStack itemStack = new ItemStack(WOOL_MATERIALS[finalI]);
                ItemMeta itemMeta = itemStack.getItemMeta();
                itemMeta.displayName(Component.text("Spawn #", NamedTextColor.GOLD)
                        .append(Component.text(finalI, NamedTextColor.YELLOW)));
                itemStack.setItemMeta(itemMeta);
                return itemStack;
            }, context -> {
                /*
                Location randomSpawn = this.randomTeamSpawnGenerator.randomizeChosenSpawn(spawn);
                this.teamSpawnRepository.save(this.gameTeam.id(), randomSpawn);
                this.gameTeam.messageSender().sendMessage(Component.text("Spawn set to #", NamedTextColor.GOLD)
                        .append(Component.text(finalI, NamedTextColor.YELLOW)));


            }));
            i++;
        }

         */
    }
}
