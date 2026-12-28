package patoporo.patoporo.cet.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.NonNullList;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnchantmentMenu.class)
public class EnchantmentMenuMixin {

    @Inject(method = "removed",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/world/inventory/EnchantmentMenu;access:Lnet/minecraft/world/inventory/ContainerLevelAccess;",
                    opcode = Opcodes.GETFIELD),
            cancellable = true)
    private void cet$preventItemReturn(Player player, CallbackInfo ci) {
        ci.cancel();
    }

    @ModifyExpressionValue(method = "quickMoveStack", at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;is(Ljava/lang/Object;)Z"))
    private boolean cet$quickMoveCurrency(boolean original, @Local(name = "stack") ItemStack stack){
        return original || stack.getMaxStackSize() >= 3;
    }

}
