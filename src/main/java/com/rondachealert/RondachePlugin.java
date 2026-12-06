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
import net.runelite.client.ui.overlay.OverlayManager;

@PluginDescriptor(name="Rondache Bash Alert", description="Read-only shield charge alert", tags={"shield", "rondache", "alert"}, enabledByDefault=false)
public class RondachePlugin extends Plugin {
    static final int RONDACHE_ID = 34719;
    @Inject private Client client;
    @Inject private OverlayManager overlays;
    @Inject private RondacheOverlay overlay;
    private volatile BashState state = BashState.HIDDEN;
    BashState state() { return state; }
    @Provides RondacheConfig provideConfig(ConfigManager manager) { return manager.getConfig(RondacheConfig.class); }
    @Override protected void startUp() { state = BashState.HIDDEN; overlays.add(overlay); }
    @Override protected void shutDown() { overlays.remove(overlay); state = BashState.HIDDEN; }
    @Subscribe public void onGameTick(GameTick event) { refresh(); }
    @Subscribe public void onItemContainerChanged(ItemContainerChanged event) { refresh(); }
    @Subscribe public void onGameStateChanged(GameStateChanged event) { state = BashState.HIDDEN; }
    private void refresh() {
        if (client.getGameState() != GameState.LOGGED_IN) { state = BashState.HIDDEN; return; }
        ItemContainer equipment = client.getItemContainer(net.runelite.api.gameval.InventoryID.WORN);
        Item shield = equipment == null ? null : equipment.getItem(EquipmentInventorySlot.SHIELD.getSlotIdx());
        boolean equipped = shield != null && shield.getId() == RONDACHE_ID;
        state = BashState.fromCharges(equipped, equipped ? client.getVarbitValue(VarbitID.RONDACHE_CHARGES) : null);
    }
}
