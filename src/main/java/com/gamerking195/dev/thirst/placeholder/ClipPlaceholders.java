package com.gamerking195.dev.thirst.placeholder;

import com.gamerking195.dev.thirst.Thirst;
import com.gamerking195.dev.thirst.ThirstManager;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;

/**
 * PlaceholderAPI expansion. The original used the pre-2.9
 * EZPlaceholderHook API, which PlaceholderAPI removed; this is the
 * same expansion (identifier gkthirst, same placeholders) written
 * against the modern PlaceholderExpansion API.
 */
public class ClipPlaceholders
extends PlaceholderExpansion
{
	private final Plugin plugin;

	public ClipPlaceholders(Plugin plugin)
	{
		this.plugin = plugin;
	}

	@Override
	public String getIdentifier()
	{
		return "gkthirst";
	}

	@Override
	public String getAuthor()
	{
		return plugin.getDescription().getAuthors().toString();
	}

	@Override
	public String getVersion()
	{
		return plugin.getDescription().getVersion();
	}

	@Override
	public boolean persist()
	{
		return true;
	}

	@Override
	public String onPlaceholderRequest(Player player, String identifier)
	{
		switch (identifier) {
			case "thirstmessage":
				return ThirstManager.getThirst().getThirstString(player);
			case "thirstbar":
				return ThirstManager.getThirst().getThirstBar(player);
			case "thirstpercent":
				return ThirstManager.getThirst().getThirstPercent(player, false);
			case "thirstremovalspeed":
				return String.format(String.valueOf(ThirstManager.getThirst().getThirstData(player).getSpeed() / 1000), "%.3f");
			case "thirstremovalamount":
				return String.valueOf(Thirst.getInstance().getYAMLConfig().removeThirst);
		}
		return null;
	}
}
