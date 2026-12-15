package com.rondachealert;
import com.google.inject.Provides;
import javax.inject.Inject;
import net.runelite.api.*;
import net.runelite.api.events.GameTick;
import net.runelite.api.gameval.VarbitID;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.ItemContainerChanged;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.game.ItemManager;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.client.ui.overlay.infobox.InfoBoxManager;

@PluginDescriptor(name="Rondache Bash Alert", description="Read-only shield charge alert", tags={"shield", "rondache", "alert"})
public class RondachePlugin extends Plugin {
    static final int RONDACHE_ID = 34719;
    @Inject private Client client;
    @Inject private OverlayManager overlays;
    @Inject private RondacheOverlay overlay;
    @Inject private RondacheConfig config;
    @Inject private InfoBoxManager infoBoxes;
    @Inject private ItemManager items;
    private RondacheInfoBox infoBox;
    private volatile BashState state = BashState.HIDDEN;
    private volatile Integer charges;
    BashState state() { return state; }
    Integer charges() { return charges; }
    @Provides RondacheConfig provideConfig(ConfigManager manager) { return manager.getConfig(RondacheConfig.class); }
    @Override protected void startUp() {
        state = BashState.HIDDEN; charges = null;
        overlays.add(overlay);
        infoBox = new RondacheInfoBox(items.getImage(RONDACHE_ID), this, config);
        infoBoxes.addInfoBox(infoBox);
    }
    @Override protected void shutDown() {
        overlays.remove(overlay);
        infoBoxes.removeInfoBox(infoBox); infoBox = null;
        state = BashState.HIDDEN; charges = null;
    }
    @Subscribe public void onGameTick(GameTick event) { refresh(); }
    @Subscribe public void onItemContainerChanged(ItemContainerChanged event) { refresh(); }
    @Subscribe public void onGameStateChanged(GameStateChanged event) { state = BashState.HIDDEN; charges = null; }
    private void refresh() {
        if (client.getGameState() != GameState.LOGGED_IN) { state = BashState.HIDDEN; charges = null; return; }
        ItemContainer equipment = client.getItemContainer(net.runelite.api.gameval.InventoryID.WORN);
        Item shield = equipment == null ? null : equipment.getItem(EquipmentInventorySlot.SHIELD.getSlotIdx());
        boolean equipped = shield != null && shield.getId() == RONDACHE_ID;
        Integer value = equipped ? client.getVarbitValue(VarbitID.RONDACHE_CHARGES) : null;
        charges = value;
        state = BashState.fromCharges(equipped, value);
    }
}
