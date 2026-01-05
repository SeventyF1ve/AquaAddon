package org.santy02.aquaaddon.managers;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.santy02.aquaaddon.AquaAddon;
import org.santy02.aquaaddon.events.FrozenChangeEvent;
import org.santy02.aquaaddon.util.Color;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FrozenManager implements Listener {
    private final Map<UUID, ItemStack> savedHelmets;
    private final ItemStack frozenHelmet;

    public FrozenManager() {
        this.savedHelmets = new HashMap<>();
        this.frozenHelmet = new ItemStack(Material.PACKED_ICE);

        ItemMeta meta = this.frozenHelmet.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(Color.translate("&bFrozen"));
            this.frozenHelmet.setItemMeta(meta);
        }

        Bukkit.getPluginManager().registerEvents(this, AquaAddon.getInstance());
    }

    @EventHandler
    public void onFrozenChange(FrozenChangeEvent event) {
        Player player = event.getPlayer();
        if (event.isFrozen()) {
            handleFrozen(player);
        } else {
            handleUnfrozen(player);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        handleUnfrozen(event.getPlayer());
    }

    private void handleFrozen(Player player) {
        ItemStack currentHelmet = player.getInventory().getHelmet();

        if (isFrozenHelmet(currentHelmet))
            return;

        if (currentHelmet != null && currentHelmet.getType() != Material.AIR) {
            savedHelmets.put(player.getUniqueId(), currentHelmet.clone());
        }

        player.getInventory().setHelmet(frozenHelmet);
        player.updateInventory();
    }

    private void handleUnfrozen(Player player) {
        ItemStack currentHelmet = player.getInventory().getHelmet();

        if (isFrozenHelmet(currentHelmet)) {
            player.getInventory().setHelmet(null);

            if (savedHelmets.containsKey(player.getUniqueId())) {
                player.getInventory().setHelmet(savedHelmets.remove(player.getUniqueId()));
            }
            player.updateInventory();
        }
    }

    private boolean isFrozenHelmet(ItemStack item) {
        return item != null && item.isSimilar(frozenHelmet);
    }
}
