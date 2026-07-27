package com.amitygilmour.simpleantidupe.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryMoveItemEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.inventory.ItemStack;

import java.util.logging.Logger;


public class NetheriteDetector implements Listener {
    // Server logger
    private final Logger logger;

    String logPrefix = "[SimpleAntiDupe]: ";

    public NetheriteDetector () {
        this.logger = Bukkit.getServer().getLogger();
    }

    // EntityPickupItemEvent - Player picked an item up
    @EventHandler
    public void onPlayerPicksUpNetherite(EntityPickupItemEvent e) {
        // Is player ?
        if (!(e.getEntity() instanceof Player player)) return;
        // Validate item
        ItemStack item = e.getItem().getItemStack();
        if ((item.getType() != Material.NETHERITE_INGOT) && (item.getType() != Material.NETHERITE_BLOCK) && (item.getType() != Material.ANCIENT_DEBRIS) && (item.getType() != Material.NETHERITE_SCRAP))  return;
        // Notify logs
        logger.warning(logPrefix + player.getDisplayName() + " acquired " + item + " in " + player.getWorld().getName() + "! Are they duping?");
    }

    // InventoryClickEvent - Player clicked an inventory
    @EventHandler
    public void onPlayerClicksNetheriteInInventory (InventoryClickEvent e) {
        // Find inventory
        if (!(e.getClickedInventory() == null)) {
            // Validate item
            ItemStack item = e.getCurrentItem();
            if ((item.getType() != Material.NETHERITE_INGOT) && (item.getType() != Material.NETHERITE_BLOCK) && (item.getType() != Material.ANCIENT_DEBRIS) && (item.getType() != Material.NETHERITE_SCRAP))  return;
            // Notify
            HumanEntity player = e.getWhoClicked();
            logger.warning(logPrefix + player.getName() + " clicked " + item + "! Are they duping?");
        }
    }

    // InventoryMoveItemEvent - Player moved items between invs.
    @EventHandler
    public void onNetheriteMovedBetweenInventories(InventoryMoveItemEvent e) {
        // Validate item
        ItemStack item = e.getItem();
        if ((item.getType() != Material.NETHERITE_INGOT) && (item.getType() != Material.NETHERITE_BLOCK) && (item.getType() != Material.ANCIENT_DEBRIS) && (item.getType() != Material.NETHERITE_SCRAP))  return;
        // Notify
        logger.warning(logPrefix+ item + "was moved from" + e.getSource() + " to" + e.getDestination() + "! Are they duping?");
    }

    // PlayerDropItemEvent - Player dropped item
    @EventHandler
    public void onNetheriteDrop(PlayerDropItemEvent e) {
        // Validate item
        Item dropped_item = e.getItemDrop();
        ItemStack item = dropped_item.getItemStack();
        if ((item.getType() != Material.NETHERITE_INGOT) && (item.getType() != Material.NETHERITE_BLOCK) && (item.getType() != Material.ANCIENT_DEBRIS) && (item.getType() != Material.NETHERITE_SCRAP))  return;
        // Get player
        Player player = e.getPlayer();
        // Notify
        logger.warning(logPrefix + player.getName() + " dropped " + item + " in " + player.getWorld().getName() + "! Are they duping?");

    }
}
