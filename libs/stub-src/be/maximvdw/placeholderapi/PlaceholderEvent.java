package be.maximvdw.placeholderapi;

import org.bukkit.entity.Player;

/** Compile-time stub of the defunct MVdWPlaceholderAPI (see libs/README). */
public class PlaceholderEvent {
    private final Player player;

    public PlaceholderEvent(Player player) {
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    public boolean isOnline() {
        return player != null && player.isOnline();
    }
}
