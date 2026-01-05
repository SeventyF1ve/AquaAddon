package org.santy02.aquaaddon.events;

import lombok.Getter;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Getter
public class FrozenChangeEvent extends Event {

    private static final HandlerList handlers = new HandlerList();

    private final Player player;
    private final boolean frozen;

    public FrozenChangeEvent(Player player, boolean frozen) {
        this.player = player;
        this.frozen = frozen;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }
}
