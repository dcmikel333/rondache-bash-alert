package com.rondachealert;

/** No readiness is inferred from hits, time, or normal special energy. */
public enum BashState {
    HIDDEN, UNKNOWN, CHARGING, READY, FULL;

    public static final int MIN_READY_CHARGES = 10;
    public static final int MAX_CHARGES = 20;

    public boolean isReady() { return this == READY || this == FULL; }

    /** Readiness means sufficient shield charge, not guaranteed attack success. */
    public static BashState fromCharges(boolean equipped, Integer charges) {
        if (!equipped) return HIDDEN;
        if (charges == null || charges < 0 || charges > MAX_CHARGES) return UNKNOWN;
        if (charges == MAX_CHARGES) return FULL;
        return charges >= MIN_READY_CHARGES ? READY : CHARGING;
    }

    public static BashState from(boolean equipped, Boolean confirmedReady) {
        if (!equipped) return HIDDEN;
        if (confirmedReady == null) return UNKNOWN;
        return confirmedReady ? READY : CHARGING;
    }
}
