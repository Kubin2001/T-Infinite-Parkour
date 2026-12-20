package org.T.tInfiniteParkour;

import org.bukkit.*;

import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.nio.Buffer;
import java.time.LocalDateTime;
import java.util.*;

public class Helpers {
    private static final Random rand = new Random();

    public static void Init() {
    }

    public static String CFormat(String s) {
        return ChatColor.translateAlternateColorCodes('&', s);
    }

    public static void SendFormated(Player p, String s) {
        p.sendMessage(Helpers.CFormat(s));
    }

    public static int GetRandom(int min, int max) {
        return rand.nextInt((max - min) + 1) + min;
    }


    public static ItemStack CreateItem(Material mat, String name, String desc) {
        ItemStack retItem = new ItemStack(mat);

        ItemMeta meta = retItem.getItemMeta();
        if(meta == null){
            Bukkit.getLogger ().info ("Cannot change item meta in Create Item Method");
            return retItem;
        }
        meta.setDisplayName(Helpers.CFormat(name));
        List<String> lore = new ArrayList<>();
        lore.add(Helpers.CFormat(desc));
        meta.setLore(lore);
        retItem.setItemMeta(meta);
        return retItem;
    }

    public static String GetItemName(Material material) {
        return material.name().toLowerCase().replace("_", " ");
    }

    public static double DistanceFromBlock(Player p, Location loc){
        World world = p.getWorld ();
        Location playerLoc = p.getLocation ();
        return  playerLoc.distance(loc);
    }

    public static Location CreateNextParkourLoc(Player p){
        Location loc = p.getLocation();
        World world = p.getWorld();
        int x = loc.getBlockX ();
        int y = loc.getBlockY ();
        int z = loc.getBlockZ ();

        int xDiff = Helpers.GetRandom (2,3);
        int zDiff = Helpers.GetRandom (2,3);
        int revX = Helpers.GetRandom (0,1);
        int revZ = Helpers.GetRandom (0,1);
        if(revX == 0){
            xDiff -= xDiff*2;
        }
        if(revZ == 0){
            zDiff -= zDiff*2;
        }

        x += xDiff;
        z += zDiff;

        loc.setX (x);
        loc.setZ (z);

        Block block = world.getBlockAt (loc);
        block.setType (Material.STONE);

        return  block.getLocation();
    }
}
