package patoporo.patoporo.cet.mixin;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.EnchantmentMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EnchantmentMenu.class)
public interface EnchantmentMenuAccessor {
    @Mutable
    @Accessor("enchantSlots")
    void cet$setEnchantmentSlots(Container container);

    @Mutable
    @Accessor("enchantSlots")
    Container cet$getEnchantmentSlots();
}

