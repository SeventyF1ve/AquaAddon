package org.santy02.aquaaddon;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import org.santy02.aquaaddon.listeners.FrozenCommandListener;
import org.santy02.aquaaddon.managers.FrozenManager;

@Getter
public class AquaAddon extends JavaPlugin {
    @Getter private static AquaAddon instance;

    private FrozenManager frozenManager;

    @Override
    public void onEnable() {
        instance = this;

        this.frozenManager = new FrozenManager();

        getServer().getPluginManager().registerEvents( new FrozenCommandListener(), this);

        getLogger().info("AquaAddon has been enabled!");
        getLogger().info("By: _Santy02");
    }

    @Override
    public void onDisable() {
        getLogger().info("AquaAddon has been disabled!");
    }

}