package com.rondachealert;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class BashStateTest
{
	@Test
	public void notEquippedIsHiddenRegardlessOfCharges()
	{
		assertEquals(BashState.HIDDEN, BashState.fromCharges(false, 20));
		assertEquals(BashState.HIDDEN, BashState.fromCharges(false, null));
	}

	@Test
	public void missingOrOutOfRangeChargesAreUnknown()
	{
		assertEquals(BashState.UNKNOWN, BashState.fromCharges(true, null));
		assertEquals(BashState.UNKNOWN, BashState.fromCharges(true, -1));
		assertEquals(BashState.UNKNOWN, BashState.fromCharges(true, 21));
	}

	@Test
	public void belowMinimumIsCharging()
	{
		assertEquals(BashState.CHARGING, BashState.fromCharges(true, 0));
		assertEquals(BashState.CHARGING, BashState.fromCharges(true, 9));
	}

	@Test
	public void minimumUpToJustBelowMaximumIsReady()
	{
		assertEquals(BashState.READY, BashState.fromCharges(true, 10));
		assertEquals(BashState.READY, BashState.fromCharges(true, 19));
	}

	@Test
	public void maximumIsFull()
	{
		assertEquals(BashState.FULL, BashState.fromCharges(true, 20));
	}

	@Test
	public void onlyReadyAndFullAreReady()
	{
		assertTrue(BashState.READY.isReady());
		assertTrue(BashState.FULL.isReady());
		assertFalse(BashState.CHARGING.isReady());
		assertFalse(BashState.UNKNOWN.isReady());
		assertFalse(BashState.HIDDEN.isReady());
	}
}
