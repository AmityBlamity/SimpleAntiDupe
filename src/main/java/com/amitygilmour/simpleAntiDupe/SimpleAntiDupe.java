package com.amitygilmour.simpleAntiDupe;

import com.amitygilmour.simpleAntiDupe.listeners.NetheriteDetector;
import org.bukkit.plugin.java.JavaPlugin;

public final class SimpleAntiDupe extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

        getServer().getPluginManager().registerEvents(new NetheriteDetector(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
