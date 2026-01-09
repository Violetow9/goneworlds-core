package com.goneworlds.agora;

import com.goneworlds.core.bukkit.CoreBukkitPlugin;
import com.google.inject.Module;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 31/03/2024
 */

public class AgoraPlugin extends CoreBukkitPlugin {

    @Override
    public @NotNull Module getPluginModule() {
        return new AgoraProductionModule(this);
    }
}
