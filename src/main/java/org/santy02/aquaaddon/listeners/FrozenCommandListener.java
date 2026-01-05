package org.santy02.aquaaddon.listeners;

import me.activated.core.plugin.AquaCore;
import me.activated.core.api.player.PlayerData;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.server.ServerCommandEvent;
import org.santy02.aquaaddon.events.FrozenChangeEvent;

public class FrozenCommandListener implements Listener {

    @EventHandler
    public void onPlayerCommand(PlayerCommandPreprocessEvent event) {
        processCommand(event.getMessage(), event.getPlayer());
    }

    @EventHandler
    public void onServerCommand(ServerCommandEvent event) {
        processCommand(event.getCommand(), null);
    }

    private void processCommand(String command, Player sender) {
        String lowerCmd = command.toLowerCase().trim();
        if (lowerCmd.startsWith("/")) {
            lowerCmd = lowerCmd.substring(1);
        }

        if (!isFreezeCommand(lowerCmd)) {
            return;
        }

        String[] args = command.split(" ");
        if (args.length < 2) {
            return;
        }

        String targetName = args[1];
        Player target = Bukkit.getPlayer(targetName);

        if (target == null) {
            return;
        }

        if (sender != null && !sender.hasPermission("aqua.command.freeze")) {
            return;
        }

        AquaCore aquaCore = (AquaCore) Bukkit.getPluginManager().getPlugin("AquaCore");
        if (aquaCore == null)
            return;

        PlayerData data = aquaCore.getPlayerManagement().getPlayerData(target.getUniqueId());
        if (data != null) {
            boolean isCurrentlyFrozen = data.isFrozen();
            boolean newFrozenState = !isCurrentlyFrozen;

            FrozenChangeEvent changeEvent = new FrozenChangeEvent(target, newFrozenState);
            Bukkit.getPluginManager().callEvent(changeEvent);
        }
    }

    private boolean isFreezeCommand(String cmd) {
        String[] aliases = { "freeze", "ss", "screenshare" };
        for (String alias : aliases) {
            if (cmd.equals(alias) || cmd.startsWith(alias + " ")) {
                return true;
            }
        }
        return false;
    }
}
