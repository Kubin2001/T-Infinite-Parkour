package org.T.tInfiniteParkour;

import org.bukkit.plugin.java.JavaPlugin;

public final class TInfiniteParkour extends JavaPlugin {

    @Override
    public void onEnable () {
        Helpers.Init ();
        ParkourManager.Init (this);
        getCommand ("place").setExecutor (new PlaceCommand ());
        getCommand ("parkour").setExecutor (new ParkourCommand ());
        getServer().getPluginManager().registerEvents(new TEventListener(this), this);

    }

    @Override
    public void onDisable () {
	// Plugin shutdown logic
    }
}
