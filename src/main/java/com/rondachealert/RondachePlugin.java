package com.rondachealert;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.AccessLevel;
import lombok.Getter;
import net.runelite.api.Client;
import net.runelite.api.EquipmentInventorySlot;
import net.runelite.api.GameState;
import net.runelite.api.Item;
import net.runelite.api.ItemContainer;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.gameval.InventoryID;
import net.runelite.api.gameval.ItemID;
import net.runelite.api.gameval.VarbitID;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.game.ItemManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.client.ui.overlay.infobox.InfoBoxManager;

@PluginDescriptor(
	name = "Rondache Bash Alert",
	description = "Read-only shield charge alert",
	tags = {"shield", "rondache", "alert"})
public class RondachePlugin extends Plugin
{
	@Inject
	private Client client;
	@Inject
	private OverlayManager overlays;
	@Inject
	private RondacheOverlay overlay;
	@Inject
	private RondacheConfig config;
	@Inject
	private InfoBoxManager infoBoxes;
	@Inject
	private ItemManager items;
	private RondacheInfoBox infoBox;

	@Getter(AccessLevel.PACKAGE)
	private volatile BashState state = BashState.HIDDEN;
	@Getter(AccessLevel.PACKAGE)
	private volatile Integer charges;

	@Provides
	RondacheConfig provideConfig(ConfigManager manager)
	{
		return manager.getConfig(RondacheConfig.class);
	}

	@Override
	protected void startUp()
	{
		overlays.add(overlay);
		infoBox = new RondacheInfoBox(items.getImage(ItemID.RONDACHE), this, config);
		infoBoxes.addInfoBox(infoBox);
	}

	@Override
	protected void shutDown()
	{
		overlays.remove(overlay);
		infoBoxes.removeInfoBox(infoBox);
		infoBox = null;
		reset();
	}

	@Subscribe
	public void onGameTick(GameTick event)
	{
		refresh();
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event)
	{
		if (event.getGameState() == GameState.LOGIN_SCREEN)
		{
			reset();
		}
	}

	private void reset()
	{
		state = BashState.HIDDEN;
		charges = null;
	}

	private void refresh()
	{
		ItemContainer equipment = client.getItemContainer(InventoryID.WORN);
		Item shield = equipment == null ? null : equipment.getItem(EquipmentInventorySlot.SHIELD.getSlotIdx());
		boolean equipped = shield != null && shield.getId() == ItemID.RONDACHE;
		charges = equipped ? client.getVarbitValue(VarbitID.RONDACHE_CHARGES) : null;
		state = BashState.fromCharges(equipped, charges);
	}
}
