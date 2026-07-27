package com.amitygilmour.simpleantidupe;

import com.amitygilmour.simpleantidupe.listeners.DupeEventListener;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.logging.Logger;

public final class SimpleAntiDupe extends JavaPlugin {
    // Logger
    private Logger logger;

    @Override
    public void onEnable() {
        this.logger = getLogger();
        getServer().getPluginManager().registerEvents(new DupeEventListener(logger), this);
        logger.info("SimpleAntiDupe enabled.");
    }

    @Override
    public void onDisable() {
        logger.info("SimpleAntiDupe disabled !!! Is server restarting ?");
    }
}
