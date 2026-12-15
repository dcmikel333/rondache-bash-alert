package com.rondachealert;
import java.awt.Color;
import java.awt.image.BufferedImage;
import net.runelite.client.ui.overlay.infobox.InfoBox;

/** Compact alternative to the overlay: the shield icon with its charge count. */
class RondacheInfoBox extends InfoBox {
    private final RondachePlugin plugin;
    private final RondacheConfig config;

    RondacheInfoBox(BufferedImage image, RondachePlugin plugin, RondacheConfig config) {
        super(image, plugin);
        this.plugin = plugin; this.config = config;
    }

    @Override public boolean render() {
        return config.infoBox() && plugin.state() != BashState.HIDDEN;
    }

    @Override public String getText() {
        Integer charges = plugin.charges();
        return plugin.state() == BashState.UNKNOWN || charges == null ? "?" : Integer.toString(charges);
    }

    @Override public Color getTextColor() {
        switch (plugin.state()) {
            case FULL: return new Color(255, 75, 75);
            case READY: return new Color(255, 221, 105);
            default: return Color.LIGHT_GRAY;
        }
    }

    @Override public String getTooltip() {
        BashState state = plugin.state();
        Integer charges = plugin.charges();
        if (state == BashState.UNKNOWN || charges == null) return "Rondache: charge unavailable";
        return "Rondache: " + charges + "/" + BashState.MAX_CHARGES + " charges - Shield Bash "
            + (state.isReady() ? "ready" : "not ready (needs " + BashState.MIN_READY_CHARGES + ")");
    }
}
