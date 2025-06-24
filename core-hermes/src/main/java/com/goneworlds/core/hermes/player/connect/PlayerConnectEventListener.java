package com.goneworlds.core.hermes.player.connect;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Continuation;
import com.velocitypowered.api.event.ResultedEvent;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.LoginEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.util.GameProfile;

import java.util.List;

/**
 * Created by Violetow9 (Paquito) on 20/02/2024
 */

public class PlayerConnectEventListener {
    private final PlayerConnectService playerConnectService;

    @Inject
    public PlayerConnectEventListener(PlayerConnectService playerConnectService) {
        this.playerConnectService = playerConnectService;
    }

    @Subscribe
    public void onLogin(LoginEvent event, Continuation continuation) {
        Player player = event.getPlayer();

        player.getGameProfile().withProperties(List.of(
                new GameProfile.Property(
                        "textures",
                        "ewogICJ0aW1lc3RhbXAiIDogMTczOTQwMjUzNDMxNywKICAicHJvZmlsZUlkIiA6ICIxZmM4ZDJiNDJjM2U0MDZkYmFhMGEzMDQ1MTY0NTk1YyIsCiAgInByb2ZpbGVOYW1lIiA6ICJuZW1lbmVtcyIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lZWQ1MDkyMmI1OThkMDcxYWNhMjhiZmQxYjg5Nzg3YjQ3YzgxN2ZhODA3ODY2YWM0YTI5ZGE1NGUxMmEwYTIwIgogICAgfQogIH0KfQ",
                        "IOVTXF2IhNy2eduXNTANNswh82ZgPBzUoluOlRFF5EqcGiqjKkYOxGnyLSwrt2utRYWOzWxyzAmUoZjVHLYOKD8hjcSeRSYLGPuUEulz66fCmcMMUai2yuH0SetjodgC3XjgWajoTqJIs5tQvmcEFyzhLFftpOfeV"
                ))
        );

        ResultedEvent.ComponentResult connectResult = this.playerConnectService.connect(
                player.getUniqueId(),
                player.getUsername(),
                player.getRemoteAddress().getAddress().toString()
        );

        event.setResult(connectResult);
        continuation.resume();
    }
}
