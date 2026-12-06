package com.rondachealert;
import net.runelite.client.config.*;
@ConfigGroup("rondachebashalert")
public interface RondacheConfig extends Config {
    @ConfigItem(keyName="pulse", name="Pulse when ready", description="Animate the alert when the shield is ready.", position=0)
    default boolean pulse() { return true; }
    @ConfigItem(keyName="showInactive", name="Show inactive indicator", description="Show the indicator even when the equipped shield is not ready or its charge is unknown.", position=1)
    default boolean showInactive() { return true; }
}
