package patoporo.patoporo.cet.client.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import patoporo.patoporo.cet.Constants;

import java.awt.*;
import java.io.IOException;
import java.nio.file.Files;

import static patoporo.patoporo.cet.client.config.ConfigManager.path;


public class ConfigLoader {
    public static JsonElement getJson(){
        try {
            String jsonInString =  Files.readString(path);
            return JsonParser.parseString(jsonInString);
        } catch (IOException e) {
            return null; // todo: if it can't read the file, it should write one and with all the defaults config
        }
    }

    public static void init(){
        JsonElement json = getJson();
        if (json == null) {
            Constants.LOG.info("abc");
            return;
        }
        var jsonObject = json.getAsJsonObject();

        loadColor(jsonObject);
        loadBoolean(jsonObject);
        loadRotation(jsonObject);


    }

    private static void loadColor(JsonObject jsonObject){
        JsonElement element = jsonObject.get("enchantColor");
        int rgb = Codec.INT.parse(JsonOps.INSTANCE, element).getOrThrow();

        CETConfigs.getInstance().setGlowingEffectColor(new Color(rgb));
    }

    private static void loadBoolean(JsonObject jsonObject){
        for (String s : ConfigManager.booleanSetterMap.keySet()) {
            JsonElement value = jsonObject.get(s);
            if (value == null) continue;

            boolean bl = Codec.BOOL.parse(JsonOps.INSTANCE, value).getOrThrow();

            ConfigManager.booleanSetterMap.get(s).set(bl);
        }
    }

    private static void loadRotation(JsonObject jsonObject){
        for (String s : ConfigManager.rotationSetterMap.keySet()) {
            JsonElement value = jsonObject.get(s);
            if (value == null) continue;

            String str = Codec.STRING.parse(JsonOps.INSTANCE, value).getOrThrow();
            ItemRotationMode mode = ItemRotationMode.fromString(str);

            ConfigManager.rotationSetterMap.get(s).set(mode);
        }
    }
}
