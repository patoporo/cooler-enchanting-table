package patoporo.patoporo.cet.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import patoporo.patoporo.cet.util.EnchantmentMenuCreator;

@Mixin(EnchantingTableBlock.class)
public class EnchantTableMixin {

    @Inject(
            method = "getMenuProvider",
            at = @At("HEAD"),
            cancellable = true
    )
    protected void cet$getMenuProvider(BlockState state, Level level, BlockPos pos, CallbackInfoReturnable<MenuProvider> cir) {
        if (!(level.getBlockEntity(pos) instanceof EnchantingTableBlockEntity table)){
            return;
        }


        cir.setReturnValue(new SimpleMenuProvider((containerId, inventory, player) ->
        {
            return EnchantmentMenuCreator.create(containerId, inventory,
                    ContainerLevelAccess.create(level, pos), (Container) (Object) table);
        }, table.getDisplayName()));
    }
}
