package com.gamerking195.dev.thirst.listener;

import com.gamerking195.dev.thirst.Thirst;
import com.gamerking195.dev.thirst.ThirstManager;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionType;
import org.bukkit.material.MaterialData;

import com.gamerking195.dev.thirst.config.YAMLConfig.ThirstItem;

public class PlayerItemConsumeListener 
implements Listener
{
	@SuppressWarnings("deprecation")
	@EventHandler
	public void onPlayerItemConsume(PlayerItemConsumeEvent event)
	{		
		for (String itemString : Thirst.getInstance().getYAMLConfig().thirstQuenchingItems)
		{
			ThirstItem item = Thirst.getInstance().getYAMLConfig().new ThirstItem(itemString);
			
			ItemStack is = new ItemStack(Material.valueOf(item.getItem()), 1);
			
			//casting due to spigot api subject to change.
			is.setData(new MaterialData(is.getType(), (byte) item.getMetaData()));

			int quenchPercent = item.getQuenchPercent();
			
			// Lakuna 1.21.1 fix: the original compared MaterialData.toString() on
			// both sides, but on modern servers the consumed item reports legacy
			// material data (e.g. LEGACY_POTION(0)) while a freshly built stack
			// reports POTION(0), so the strings never matched and drinking never
			// restored thirst. Compare the data bytes instead.
			boolean matches = is.getType() == event.getItem().getType() && event.getItem().getData().getData() == is.getData().getData();

			// Lakuna 1.21.1 fix (review): on modern servers every potion has
			// data byte 0 (the kind moved to PotionMeta), so the byte comparison
			// above would match every drinkable potion. In the original (1.12)
			// semantics a plain POTION entry meant a water bottle, so potion
			// entries now additionally require a water potion.
			if (matches && (is.getType() == Material.POTION || is.getType() == Material.SPLASH_POTION || is.getType() == Material.LINGERING_POTION)) {
				matches = event.getItem().getItemMeta() instanceof PotionMeta
						&& ((PotionMeta) event.getItem().getItemMeta()).getBasePotionType() == PotionType.WATER;
			}

			if (matches) {
                if (Thirst.getInstance().getYAMLConfig().itemConsumption || ThirstManager.getThirst().getPlayerThirst(event.getPlayer()) != 100)
                    ThirstManager.getThirst().setThirst(event.getPlayer(), ThirstManager.getThirst().getPlayerThirst(event.getPlayer()) + quenchPercent);
                else {
                    event.getPlayer().sendMessage(ChatColor.translateAlternateColorCodes('&', Thirst.getInstance().getYAMLConfig().itemConsumeMessage.replace("%player%", event.getPlayer().getName())));
                    event.setCancelled(true);
                }
            }
		}
	}
}
