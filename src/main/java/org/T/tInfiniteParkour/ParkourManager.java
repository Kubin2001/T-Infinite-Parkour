package org.T.tInfiniteParkour;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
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
    private static int maxDistance = 10;

    public static void Init(Plugin plugin){
	new BukkitRunnable (){
	    @Override
	    public void run(){
            if(counter % 20 == 0){
                Bukkit.getLogger ().info ("Iteration: " + counter);
                counter++;
            }

            if(playersData.isEmpty ()){
                return;
            }

            Iterator<Map.Entry<UUID, ParkourData>> iter = playersData.entrySet ().iterator ();

            while(iter.hasNext ()){
                var entry = iter.next (); // Has next increments iterator and return current element
                ParkourData pData = entry.getValue();
                // Check if player is not to far from current block
                Player p = Bukkit.getPlayer(entry.getKey());
                if(p == null){
                    iter.remove();
                    Bukkit.getLogger().info("Waring this should not happened null player in players data");
                    continue;
                }
                double distance = Helpers.DistanceFromBlock(p,pData.nextBlock);
                if(distance > maxDistance){
                    iter.remove();
                    p.sendMessage("You lost you score: TODO");
                    continue;
                }
                // TODO Spawn new block if player stands on next block

            }

	    }
	}.runTaskTimer (plugin, 0L, 5L); // 5L = every 5 ticks
    }

    public static boolean Add(UUID uuid){
        Player p = Bukkit.getPlayer(uuid);
        if(p == null){
            return false;
        }
        if(playersData.containsKey (uuid)){
            return false;
        }
        World world = p.getWorld();
        Location startBlock = new Location(p.getWorld(), 120, 100,100);
        Location playerStart = new Location(p.getWorld(), 120, 103,100);
        Block block = world.getBlockAt (startBlock);
        block.setType (Material.STONE);
        p.teleport(playerStart);
        Location nextBlock = Helpers.CreateNextParkourLoc(p);

        ParkourData data = new ParkourData();
        data.currentBlock = startBlock;
        data.nextBlock = nextBlock;
        playersData.put (uuid, data);
        return true;
    }

    public static boolean Remove(UUID uuid){
        if(!playersData.containsKey (uuid)){
            return false;
        }
        ParkourData data =  playersData.remove (uuid);
        World world = data.currentBlock.getWorld();
        if(world == null){
            return  true;
        }
        Block currentBlock = world.getBlockAt(data.currentBlock);
        currentBlock.setType(Material.AIR);
        Block nextBlock = world.getBlockAt(data.nextBlock);
        nextBlock.setType(Material.AIR);
        return true;
    }
}
