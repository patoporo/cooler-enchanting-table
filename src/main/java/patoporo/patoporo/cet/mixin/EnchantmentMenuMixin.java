package patoporo.patoporo.cet.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.EnchantmentMenu;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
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


}
