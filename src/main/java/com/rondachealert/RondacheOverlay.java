package com.rondachealert;

import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;

class RondacheOverlay extends Overlay
{
	private final RondachePlugin plugin;
	private final RondacheConfig config;

	@Inject
	RondacheOverlay(RondachePlugin plugin, RondacheConfig config)
	{
		this.plugin = plugin;
		this.config = config;
		setPosition(OverlayPosition.TOP_RIGHT);
		setLayer(OverlayLayer.ABOVE_WIDGETS);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (config.infoBox())
		{
			return null;
		}
		BashState state = plugin.getState();
		if (!state.isReady() && !config.showInactive())
		{
			return null;
		}
		return BashRenderer.draw(graphics, state, System.nanoTime() / 1_000_000L, config.pulse());
	}
}
