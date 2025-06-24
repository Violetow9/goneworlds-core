package com.goneworlds.core.daemon.phase.starting;

import org.bukkit.event.Listener;

/**
 * Created by Violetow9 on 4/1/25
 */

public class StartingSpawnMenuListener implements Listener {

    /*

    private static final Logger LOGGER = LoggerFactory.getLogger(StartingPhaseSpawnMenuListener.class);

    private final TaskService taskService;
    private final PlayerAdapter playerAdapter;
    private final MenuService menuService;
    private final GameMap gameMap;
    private final TeamService teamService;
    private final TeamSpawnRepository teamSpawnRepository;

    @Inject
    public StartingPhaseSpawnMenuListener(
            TaskService taskService,
            PlayerAdapter playerAdapter,
            MenuService menuService,
            GameMap gameMap,
            TeamService teamService,
            TeamSpawnRepository teamSpawnRepository
    ) {
        this.taskService = taskService;
        this.playerAdapter = playerAdapter;
        this.menuService = menuService;
        this.gameMap = gameMap;
        this.teamService = teamService;
        this.teamSpawnRepository = teamSpawnRepository;
    }

    @EventHandler
    public void onPhaseStart(GamePhaseStartEvent event) {
        /*
        for (Team team : this.teamService
                .filterTeams(new OnlineTeamFilterer(this.playerAdapter))
        ) {
            GamePlayer leader = team.players().leader();
            Player bukkitLeader = this.playerAdapter
                    .fromUuid(leader.id())
                    .orElse(null);

            if (bukkitLeader == null || !bukkitLeader.isConnected()) {
                TeamPlayers players = team.players().filter(new CompositeGamePlayerFilterer(List.of(
                        new ExceptGamePlayerFilterer(leader.id()),
                        new OnlineGamePlayerFilterer(this.playerAdapter)
                )));

                if (players.isEmpty()) {
                    continue;
                }

                Player newLeaderPlayer = players.toList().getFirst().player().orElse(null);
                if (newLeaderPlayer == null) {
                    LOGGER.warn("Could not find a player to be the leader of team {}", team.id());
                    continue;
                }

                leader = newLeaderPlayer;
            }

            leader.playSound(leader, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.2f, 0f);
            this.menuService.openMenu(leader, new SelectTeamSpawnMenuAdapter(
                    this.taskService,
                    this.menuService,
                    this.gameMap,
                    this.teamSpawnRepository,
                    this.randomTeamSpawnGenerator,
                    team
            ));
        }
    }
         */
}
