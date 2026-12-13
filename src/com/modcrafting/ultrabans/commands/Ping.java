/* COPYRIGHT (c) 2013 Deathmarine (Joshua McCurry)
 * This file is part of Ultrabans.
 * Ultrabans is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * Ultrabans is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with Ultrabans.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.modcrafting.ultrabans.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.modcrafting.ultrabans.Ultrabans;

public class Ping extends CommandHandler{
	public Ping(Ultrabans instance) {
		super(instance);
	}

	public String command(final CommandSender sender, Command command, String[] args) {
		Player p = null;
		if(args.length>0){
			p = plugin.getServer().getPlayer(args[0]);
			if(p==null)
				return lang.getString("Ping.Failed");
		} else if(sender instanceof Player){
			p = (Player) sender;
		}
		if(p==null)
			return lang.getString("Ping.Failed");
		String msg = lang.getString("Ping.Personal");
		if(msg.contains(Ultrabans.VICTIM))
			msg = msg.replace(Ultrabans.VICTIM, p.getName());
		if(msg.contains(Ultrabans.AMOUNT))
			msg = msg.replace(Ultrabans.AMOUNT, String.valueOf(p.getPing()));
		return msg;
	}
}
