package com.rondachealert;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import org.junit.Test;

public class BashRendererTest
{
	/** A pixel on the top of the ring, which is where the pulse is most visible. */
	private static final int RING_X = 23;
	private static final int RING_Y = 5;
	private static final long HALF_PULSE_MS = 600;

	@Test
	public void readyPulsesWhenEnabled()
	{
		assertNotEquals(ring(BashState.READY, 0, true), ring(BashState.READY, HALF_PULSE_MS, true));
	}

	@Test
	public void readyDoesNotPulseWhenDisabled()
	{
		assertEquals(ring(BashState.READY, 0, false), ring(BashState.READY, HALF_PULSE_MS, false));
	}

	@Test
	public void fullPulsesWhenEnabled()
	{
		assertNotEquals(ring(BashState.FULL, 0, true), ring(BashState.FULL, HALF_PULSE_MS, true));
		assertTrue(textDifference(image(BashState.FULL, 0, true), image(BashState.FULL, HALF_PULSE_MS, true)) > 0);
	}

	@Test
	public void fullDoesNotPulseWhenDisabled()
	{
		assertEquals(ring(BashState.FULL, 0, false), ring(BashState.FULL, HALF_PULSE_MS, false));
		assertEquals(0, textDifference(image(BashState.FULL, 0, false), image(BashState.FULL, HALF_PULSE_MS, false)));
	}

	@Test
	public void inactiveStatesNeverPulse()
	{
		assertEquals(ring(BashState.UNKNOWN, 0, true), ring(BashState.UNKNOWN, HALF_PULSE_MS, true));
		assertEquals(ring(BashState.CHARGING, 0, true), ring(BashState.CHARGING, HALF_PULSE_MS, true));
	}

	@Test
	public void hiddenDrawsNothing()
	{
		assertEquals(0, ring(BashState.HIDDEN, 0, true));
	}

	@Test
	public void onlyFullIsRed()
	{
		BufferedImage full = image(BashState.FULL, 0, true);
		BufferedImage ready = image(BashState.READY, 0, true);
		assertTrue(isRed(full.getRGB(RING_X, RING_Y)));
		assertTrue(redPixels(full, 48, 10, 210, 35) > 0);
		assertTrue(!isRed(ready.getRGB(RING_X, RING_Y)));
		assertEquals(0, redPixels(ready, 48, 10, 210, 35));
	}

	private static int ring(BashState state, long timeMs, boolean pulse)
	{
		return image(state, timeMs, pulse).getRGB(RING_X, RING_Y);
	}

	private static boolean isRed(int rgb)
	{
		Color c = new Color(rgb, true);
		return c.getRed() > 120 && c.getRed() > 2 * c.getGreen() && c.getRed() > 2 * c.getBlue();
	}

	private static int redPixels(BufferedImage i, int x1, int y1, int x2, int y2)
	{
		int count = 0;
		for (int y = y1; y < y2; y++)
		{
			for (int x = x1; x < x2; x++)
			{
				if (isRed(i.getRGB(x, y)))
				{
					count++;
				}
			}
		}
		return count;
	}

	/** Number of differing pixels in the label area. */
	private static int textDifference(BufferedImage a, BufferedImage b)
	{
		int count = 0;
		for (int y = 10; y < 35; y++)
		{
			for (int x = 48; x < 210; x++)
			{
				if (a.getRGB(x, y) != b.getRGB(x, y))
				{
					count++;
				}
			}
		}
		return count;
	}

	private static BufferedImage image(BashState state, long timeMs, boolean pulse)
	{
		BufferedImage i = new BufferedImage(BashRenderer.WIDTH, BashRenderer.HEIGHT, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = i.createGraphics();
		BashRenderer.draw(g, state, timeMs, pulse);
		g.dispose();
		return i;
	}
}
