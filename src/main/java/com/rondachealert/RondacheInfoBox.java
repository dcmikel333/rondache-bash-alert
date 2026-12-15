package com.rondachealert;

import java.awt.Color;
import java.awt.image.BufferedImage;
import net.runelite.client.ui.overlay.infobox.InfoBox;

/**
 * Compact alternative to the overlay: the shield icon with its charge count.
 */
class RondacheInfoBox extends InfoBox
{
	private final RondachePlugin plugin;
	private final RondacheConfig config;

	RondacheInfoBox(BufferedImage image, RondachePlugin plugin, RondacheConfig config)
	{
		super(image, plugin);
		this.plugin = plugin;
		this.config = config;
	}

	@Override
	public String getText()
	{
		Integer charges = plugin.getCharges();
		return plugin.getState() == BashState.UNKNOWN || charges == null ? "?" : Integer.toString(charges);
	}

	@Override
	public Color getTextColor()
	{
		switch (plugin.getState())
		{
			case FULL:
				return BashRenderer.FULL_TEXT;
			case READY:
				return BashRenderer.READY_TEXT;
			default:
				return Color.LIGHT_GRAY;
		}
	}

	@Override
	public boolean render()
	{
		return config.infoBox() && plugin.getState() != BashState.HIDDEN;
	}

	@Override
	public String getTooltip()
	{
		BashState state = plugin.getState();
		Integer charges = plugin.getCharges();
		if (state == BashState.UNKNOWN || charges == null)
		{
			return "Rondache: charge unavailable";
		}
		return "Rondache: " + charges + "/" + BashState.MAX_CHARGES + " charges - Shield Bash "
			+ (state.isReady() ? "ready" : "not ready (needs " + BashState.MIN_READY_CHARGES + ")");
	}
}
