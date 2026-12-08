package org.T.tInfiniteParkour;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

public class ParkourManager {
    private static Map<UUID,ParkourData > playersData = new HashMap<UUID,ParkourData> ();
    private static long counter = 0L;

    public static void Init(Plugin plugin){
	new BukkitRunnable (){
	    @Override
	    public void run(){
		if(counter % 100 == 0){
			Bukkit.getLogger ().info ("Iteration: " + counter);
		}
		counter++;
		if(playersData.isEmpty ()){
		    return;
		}

		Iterator<Map.Entry<UUID, ParkourData>> iter = playersData.entrySet ().iterator ();

		while(iter.hasNext ()){

		    var entry = iter.next (); // Has next increments iterator and return current element
		    // TODO

		}

	    }
	}.runTaskTimer (plugin, 0L, 5L); // 5L = every 5 ticks
    }

    public static boolean Add(Player player){
	UUID uuid = player.getUniqueId ();
	if(playersData.containsKey (uuid)){
	    return false;
	}
	playersData.put (uuid, new ParkourData ());
	return true;
    }
}
