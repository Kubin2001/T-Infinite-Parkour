package org.T.tInfiniteParkour;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;

public class TEventListener implements org.bukkit.event.Listener{
    public Plugin plugin = null;

    public TEventListener(Plugin plugin){
        this.plugin = plugin;
    }

    @EventHandler
    public void OnLeave(PlayerQuitEvent event){
        Player p = event.getPlayer();
        boolean outcome =  ParkourManager.Remove(p.getUniqueId());
        if(outcome){
            Bukkit.getLogger().info(p.getName() + " removed from parkour list");
        }
        else{
            Bukkit.getLogger().info(p.getName() + " was not in parkour list");
        }

    }
}
