package com.rondachealert;

import java.awt.*;
import java.awt.geom.*;

/** Shared read-only drawing code; no mouse or keyboard hooks. */
public final class BashRenderer {
    public static final int WIDTH = 214, HEIGHT = 46;
    private BashRenderer() {}
    public static Dimension draw(Graphics2D source, BashState state, long elapsedMs, boolean pulse) {
        if (state == BashState.HIDDEN) return null;
        Graphics2D g = (Graphics2D) source.create();
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            boolean ready = state.isReady();
            boolean full = state == BashState.FULL;
            double phase = (1 + Math.cos(2 * Math.PI * (Math.floorMod(elapsedMs, 1200L)) / 1200.0)) / 2;
            float intensity = ready && pulse ? (float)(0.52 + 0.48 * phase) : 1f;
            g.setColor(new Color(35, 29, 22, 225)); g.fillRoundRect(1, 5, WIDTH - 2, 36, 9, 9);
            g.setColor(new Color(110, 99, 78)); g.drawRoundRect(1, 5, WIDTH - 3, 35, 9, 9);
            g.setColor(new Color(28, 30, 31)); g.fillOval(3, 3, 40, 40);
            g.setColor(ready ? (full ? new Color(255, 57, 57, Math.round(255 * intensity)) : new Color(240, 199, 86, Math.round(255 * intensity))) : new Color(105, 106, 105));
            g.setStroke(new BasicStroke(3)); g.drawOval(5, 5, 36, 36);
            g.setColor(ready ? (full ? new Color(145, 25, 30, Math.round(255 * intensity)) : new Color(31, 90, 150)) : new Color(56, 60, 65)); g.fillOval(8, 8, 30, 30);
            Path2D shield = new Path2D.Double();
            shield.moveTo(23, 10); shield.lineTo(34, 15); shield.lineTo(31, 27); shield.quadTo(28, 34, 23, 36); shield.quadTo(17, 33, 15, 27); shield.lineTo(12, 15); shield.closePath();
            g.setColor(ready ? new Color(212, 223, 234) : new Color(135, 138, 142)); g.fill(shield);
            g.setColor(new Color(47, 49, 52)); g.setStroke(new BasicStroke(1.5f)); g.draw(shield); g.fillOval(20, 19, 6, 6);
            String label = ready ? "Shield Bash Ready" : state == BashState.UNKNOWN ? "Charge unavailable" : "Shield Bash Not Ready";
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
            g.setColor(Color.BLACK); g.drawString(label, 49, 28);
            g.setColor(ready ? (full ? new Color(255, 75, 75, Math.round(255 * intensity)) : new Color(255, 221, 105, Math.round(255 * intensity))) : new Color(178, 175, 165)); g.drawString(label, 48, 27);
            return new Dimension(WIDTH, HEIGHT);
        } finally { g.dispose(); }
    }
}
