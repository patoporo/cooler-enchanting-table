package patoporo.patoporo.cet.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import patoporo.patoporo.cet.util.ImplementedContainer;


@Mixin(EnchantingTableBlockEntity.class)
public abstract class EnchantingTableBlockEntityMixin extends BlockEntity implements ImplementedContainer {
    @Unique
    private final NonNullList<ItemStack> cet$container = NonNullList.withSize(2, ItemStack.EMPTY);

    @Unique
    private Runnable cet$changeFunction = () -> {};

    public EnchantingTableBlockEntityMixin(BlockEntityType<?> type, BlockPos worldPosition, BlockState blockState) {
        super(type, worldPosition, blockState);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        cet$setChanged();
        if (level == null) {
            return;
        }
        level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }


    @Override
    public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public NonNullList<ItemStack> cet$getItems() {
        return cet$container;
    }

    @Override
    public void cet$setChanged() {
        cet$changeFunction.run();
    }

    @Unique
    public void setCet$changeFunction(Runnable cet$changeFunction) {
        this.cet$changeFunction = cet$changeFunction;
    }

    @Inject(method = "saveAdditional", at = @At("TAIL"))
    public void saveContainer(ValueOutput output, CallbackInfo ci){
        ContainerHelper.saveAllItems(output, cet$container);
    }

    @Inject(method = "loadAdditional", at = @At("TAIL"))

    public void loadContainer(ValueInput input, CallbackInfo ci){
        for (int i = 0; i < cet$container.size(); i++) {
            cet$container.set(i, ItemStack.EMPTY);
        }
        ContainerHelper.loadAllItems(input, cet$container);
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }


}
