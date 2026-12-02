package com.gamerking195.dev.autoupdaterapi;

import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Compile-time stub of the defunct AutoUpdaterAPI (see libs/README).
 * The original library was only distributed from the author's own
 * repository, which no longer exists. update() is a no-op here; the
 * stub is never packaged into the plugin jar (system scope).
 */
public class Updater {
    public Updater(Player initiator, JavaPlugin plugin, int resourceId, UpdateLocale locale, boolean delete, boolean silent) {
    }

    public void update() {
    }
}
