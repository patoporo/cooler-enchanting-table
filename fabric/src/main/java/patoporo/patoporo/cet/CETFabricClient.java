package patoporo.patoporo.cet;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import patoporo.patoporo.cet.client.config.ConfigLoader;
import patoporo.patoporo.cet.client.config.ConfigManager;

public class CETFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ConfigManager.path = FabricLoader.getInstance().getConfigDir().resolve("cet_configs.json5");

        ConfigLoader.init();
    }
}
