package com.goneworlds.core.daemon.team;

/**
 * Created by Violetow9 on 31/10/2024
 */

public class TeamPrivacyChatFormatter {
    /*
    private final TeamService teamService;

    public TeamPrivacyChatFormatter(PlayerChatFormatter delegate, TeamService teamService) {
        super(delegate);
        this.teamService = teamService;
    }

    @Override
    public void formatMessage(@NotNull PlayerChat playerChat, @NotNull Set<Audience> viewers, TextComponent.@NotNull Builder formattedMessageBuilder) {
        Team team = this.teamService.findTeamByPlayerId(playerChat.playerId()).orElseThrow();

        boolean isTeamMessage = !playerChat.message().startsWith("!");
        if (isTeamMessage) {
            formattedMessageBuilder.append(Component.text("(", team.color().textColor()))
                    .append(Component.text("Équipe", team.color().textColor())
                            .append(Component.text(")"))
                            .append(Component.space()));
        }

        super.formatMessage(playerChat, viewers, formattedMessageBuilder);
        viewers.removeIf(audience -> audience instanceof Player viewer && !team.players().contains(viewer.getUniqueId()));
    }

     */
}
