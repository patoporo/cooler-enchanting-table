package patoporo.patoporo.cet.config;

import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.controller.ColorControllerBuilder;
import dev.isxander.yacl3.api.controller.EnumControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.network.chat.Component;
import patoporo.patoporo.cet.client.config.CETConfigs;
import patoporo.patoporo.cet.client.config.DefaultConfig;
import patoporo.patoporo.cet.client.config.ItemRotationMode;

import java.awt.*;

public class CETCategories {
    public static CETConfigs CETConfigs = patoporo.patoporo.cet.client.config.CETConfigs.getInstance();

    public static ConfigCategory generalCategory(){
        var renderOption = Option.<Boolean>createBuilder()
                .name(Component.literal("render book"))
                .description(OptionDescription.of(Component.literal("enable if you want the item to displayed on top of the vanilla book")))
                .binding(
                        DefaultConfig.renderBookByDefault,
                        CETConfigs::renderBookByDefault,
                        CETConfigs::setRenderBookByDefault
                )
                .controller(TickBoxControllerBuilder::create)
                .build();

        var bookOption = Option.<Boolean>createBuilder()
                .name(Component.literal("render book 3d model"))
                .description(OptionDescription.of(Component.literal("disable if you want books to be displayed with 2d texture")))
                .binding(
                        DefaultConfig.renderBookAsModel,
                        CETConfigs::renderBookAsModel,
                        CETConfigs::setRenderBookAsModel
                )
                .controller(TickBoxControllerBuilder::create)
                .build();


        return ConfigCategory.createBuilder().name(Component.literal("General"))
                .option(renderOption)
                .option(bookOption)
                .build();
    }

    public static ConfigCategory glowingItemCategory(){
        var glowOption = Option.<Boolean>createBuilder()
                .name(Component.literal("glowing effect"))
                .description(OptionDescription.of(Component.literal("should enchanted items have a glowing effect")))
                .binding(
                        DefaultConfig.enchantedGlow,
                        CETConfigs::doEnchantedGlow,
                        CETConfigs::setEnchantedGlow
                )
                .controller(TickBoxControllerBuilder::create)
                .build();

        var hasColorOption = Option.<Boolean>createBuilder()
                .name(Component.literal("colored glowing effect"))
                .description(OptionDescription.of(Component.literal("should the glowing effect for enchanted items a color")))
                .binding(
                        DefaultConfig.glowHaveColor,
                        CETConfigs::isGlowHaveColor,
                        CETConfigs::setGlowHaveColor
                )
                .controller(TickBoxControllerBuilder::create)
                .build();
        var colorOption = Option.<Color>createBuilder()
                .name(Component.literal("enchanted item color"))
                .description(OptionDescription.of(Component.literal("changes the color of the item you are displaying")))
                .binding(
                        DefaultConfig.glowingEffectColor,
                        CETConfigs::getGlowingEffectColor,
                        CETConfigs::setGlowingEffectColor
                )
                .controller(opt ->  ColorControllerBuilder.create(opt).allowAlpha(false))
                .build();

        return ConfigCategory.createBuilder().name(Component.literal("Glowing Items"))
                .option(glowOption)
                .option(hasColorOption)
                .option(colorOption)
                .build();
    }
    public static ConfigCategory itemCategory() {
        var renderOption = Option.<Boolean>createBuilder()
                .name(Component.literal("items render"))
                .description(OptionDescription.of(Component.literal("disable if you don't want items to be displayed")))
                .binding(
                        DefaultConfig.isItemWorkerActive,
                        CETConfigs::isItemWorkerActive,
                        CETConfigs::setIsItemWorkerActive
                )
                .controller(TickBoxControllerBuilder::create)
                .build();
        var rotationOption = Option.<ItemRotationMode>createBuilder()
                .name(Component.literal("item rotation"))
                .description(OptionDescription.of(Component.literal("changes how the items rotate")))
                .binding(
                        DefaultConfig.itemRotationOption,
                        CETConfigs::getItemRotationOption,
                        CETConfigs::setItemRotationOption
                )
                .controller(opt -> EnumControllerBuilder.create(opt)
                        .enumClass(ItemRotationMode.class))
                .build();
        var currencyOption = Option.<Boolean>createBuilder()
                .name(Component.literal("render lapis"))
                .description(OptionDescription.of(Component.literal("enable for rendering lapis")))
                .binding(
                        DefaultConfig.renderCurrency,
                        CETConfigs::isRenderCurrency,
                        CETConfigs::setRenderCurrency
                )
                .controller(TickBoxControllerBuilder::create)
                .build();

        return ConfigCategory.createBuilder().name(Component.literal("Items Models"))
                .option(renderOption)
                .option(currencyOption)
                .option(rotationOption)
                .build();
    }

    public static ConfigCategory playerModelCategory(){
        var renderOption = Option.<Boolean>createBuilder()
                .name(Component.literal("player model render"))
                .description(OptionDescription.of(Component.literal("disable if you don't want player models to be displayed")))
                .binding(
                        DefaultConfig.isPlayerModelWorkerActive,
                        CETConfigs::isPlayerModelWorkerActive,
                        CETConfigs::setIsPlayerModelWorkerActive
                )
                .controller(TickBoxControllerBuilder::create)
                .build();

        var rotationOption = Option.<ItemRotationMode>createBuilder()
                .name(Component.literal("player model rotation"))
                .description(OptionDescription.of(Component.literal("changes how the model rotates")))
                .binding(
                        DefaultConfig.playerModelRotationOption,
                        CETConfigs::getPlayerModelRotationOption,
                        CETConfigs::setPlayerModelRotationOption
                )
                .controller(opt -> EnumControllerBuilder.create(opt)
                        .enumClass(ItemRotationMode.class))
                .build();

        return ConfigCategory.createBuilder().name(Component.literal("Player Model"))
                .option(renderOption)
                .option(rotationOption)
                .build();
    }
}
