package patoporo.patoporo.cet.client.config;

import com.google.gson.Gson;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import patoporo.patoporo.cet.client.render.workers.util.RotationFunction;
import patoporo.patoporo.cet.client.util.Setter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class ConfigManager {
    public static Path path;
    public static final Codec<CETConfigs> codec = RecordCodecBuilder.create(instance ->
            instance.group(
                Codec.INT.fieldOf("enchantColor").forGetter(obj -> obj.getGlowingEffectColor().getRGB()),
                Codec.BOOL.fieldOf("glowHasColor").forGetter(CETConfigs::isGlowHaveColor),
                Codec.BOOL.fieldOf("enchantedGlow").forGetter(CETConfigs::doEnchantedGlow),
                Codec.BOOL.fieldOf("renderPlayerModels").forGetter(CETConfigs::isPlayerModelWorkerActive),
                Codec.BOOL.fieldOf("renderItems").forGetter(CETConfigs::isItemWorkerActive),
                Codec.BOOL.fieldOf("alwaysRenderBook").forGetter(CETConfigs::renderBookByDefault),
                Codec.BOOL.fieldOf("renderBookModel").forGetter(CETConfigs::renderBookAsModel),
                Codec.BOOL.fieldOf("renderCurrency").forGetter(CETConfigs::isRenderCurrency),
                Codec.STRING.fieldOf("itemRotation").forGetter(config -> config.getItemRotationOption().name()),
                Codec.STRING.fieldOf("playerRotation").forGetter(config -> config.getPlayerModelRotationOption().name())
                    )
            .apply(instance, ((color, glowHasColor, enchantedGlow, renderPlayerModels, renderItems, alwaysRenderBook, renderBookModel, renderCurrency, itemR, pr) -> CETConfigs.getInstance()))
    );
    public static Map<String, Setter<Boolean>> booleanSetterMap;
    public static Map<String, Setter<ItemRotationMode>> rotationSetterMap;

    public static CETConfigs configs;


    public static void saveFile(){
        try {
            Files.writeString(path, new Gson().toJson(codec.encodeStart( JsonOps.INSTANCE, CETConfigs.getInstance()).getOrThrow()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    static
    {
        configs = CETConfigs.getInstance();
        booleanSetterMap = new HashMap<>();
        rotationSetterMap = new HashMap<>();
        booleanSetterMap.put("glowHasColor", (configs::setGlowHaveColor));
        booleanSetterMap.put("enchantedGlow", (configs::setEnchantedGlow));
        booleanSetterMap.put("renderPlayerModels", (configs::setIsPlayerModelWorkerActive));

        booleanSetterMap.put("renderItems", (configs::setIsItemWorkerActive));
        booleanSetterMap.put("alwaysRenderBook", (configs::setRenderBookByDefault));
        booleanSetterMap.put("renderBookModel", (configs::setRenderBookAsModel));

        booleanSetterMap.put("renderCurrency", (configs::setRenderCurrency));
        rotationSetterMap.put("itemRotation", configs::setItemRotationOption);
        rotationSetterMap.put("playerRotation", configs::setPlayerModelRotationOption);

    }
}
