package com.rondachealert;
import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;
public class DevLauncher {
    public static void main(String[] args) throws Exception {
        ExternalPluginManager.loadBuiltin(RondachePlugin.class);
        RuneLite.main(args);
    }
}
