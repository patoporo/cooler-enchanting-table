package patoporo.patoporo.cet.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import patoporo.patoporo.cet.ImplementedContainer;
import patoporo.patoporo.cet.client.EnchantTableRenderStateDuck;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.EnchantTableRenderer;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnchantTableRenderer.class)
public class EnchantTableRendererMixin {

    @Inject(
        method = "extractRenderState(Lnet/minecraft/world/level/block/entity/EnchantingTableBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/EnchantTableRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V",
        at = @At(value = "TAIL"))
    private void saveItem(EnchantingTableBlockEntity blockEntity, EnchantTableRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress, CallbackInfo ci){
        EnchantTableRenderStateDuck duck = (EnchantTableRenderStateDuck) (Object) state;
//        LoggerFactory.getLogger("from load").info("Extracting item: {}", ((ImplementedContainer) (Object) blockEntity).getItem(0));
        boolean serverHasCET = ((Object) blockEntity instanceof Container);
        if (!serverHasCET){
            duck.cet$setItem(new ItemStack(Items.BOOK));
            return;
        }
        duck.cet$setItem(((ImplementedContainer) (Object) blockEntity).getItem(0));

        if (blockEntity.getLevel() == null) {
            return;

        }
        duck.cet$setLight(blockEntity.getLevel(), blockEntity.getBlockPos());
        duck.cet$calculateColor(blockEntity.getLevel().getRandom());


//            var distance = Math.sqrt(cet$player.distanceToSqr(blockEntity.getBlockPos().getX() + 0.5f, blockEntity.getBlockPos().getY() + 0.5f, blockEntity.getBlockPos().getZ() + 0.5f));
        double a = (cameraPosition.x() - (blockEntity.getBlockPos().getX() + 0.5F));
        double b = (cameraPosition.z() - (blockEntity.getBlockPos().getZ() + 0.5F));

        duck.setCet$rotation((float) (Math.atan2(b, a) + Math.toRadians(90)));

    }


    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/EnchantTableRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At(
                    value = "HEAD"),
        cancellable = true)
    private void cet$swapItem(EnchantTableRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera, CallbackInfo ci){

        var duck = (EnchantTableRenderStateDuck) (Object) state;

        if (duck.cet$getItem().isEmpty() || duck.getCet$rotation() == null){
            ci.cancel();
            return;
        }
        var itemState = new ItemStackRenderState();

        Minecraft.getInstance().getItemModelResolver().updateForTopItem(
            itemState, duck.cet$getItem(), ItemDisplayContext.GUI, null, null, 0
        );
        poseStack.pushPose();
        poseStack.translate(0.5f, 1.15f, 0.5f);
        poseStack.scale(0.5f, 0.6f, 0.5f);

        poseStack.rotate(Axis.YP, -duck.getCet$rotation());









        itemState.submit(
                poseStack, submitNodeCollector, duck.cet$getLight(), OverlayTexture.NO_OVERLAY, duck.getCet$targetColor()
        );
        poseStack.popPose();


        ci.cancel();
    }
}
