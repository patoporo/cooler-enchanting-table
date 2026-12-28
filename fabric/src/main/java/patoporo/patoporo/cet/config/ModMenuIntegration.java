package patoporo.patoporo.cet.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;
import patoporo.patoporo.cet.Constants;
import patoporo.patoporo.cet.client.config.ConfigManager;

public class ModMenuIntegration implements ModMenuApi {
    public static boolean gay;
    public static boolean isGay(){
        return gay;
    }

    @Override
    public @NonNull ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parentScreen -> YetAnotherConfigLib.createBuilder()
                .title(Component.literal("Cooler Enchanting Table"))
                .category(CETCategories::generalCategory)
                .category(CETCategories::itemCategory)
                .category(CETCategories::glowingItemCategory)
                .category(CETCategories::playerModelCategory)
                .save(ConfigManager::saveFile)
                .build()
                .generateScreen(parentScreen);
    }
}
