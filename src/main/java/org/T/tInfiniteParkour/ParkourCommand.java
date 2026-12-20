package org.T.tInfiniteParkour;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ParkourCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sen, Command command, String label, String[] args){
	if(!(sen instanceof Player p)){
	    Bukkit.getLogger ().info ("Must be called as player aborting");
	    return true;
	}


	if(!ParkourManager.Add(p.getUniqueId())){
	    Helpers.SendFormated (p, "&4You are already in parkour");
	    return true;
	}
	Helpers.SendFormated (p, "&2Joining parkour");

	return true;

    }

}
