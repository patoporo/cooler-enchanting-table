package patoporo.patoporo.cet.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.EnchantTableRenderer;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.Container;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import patoporo.patoporo.cet.Constants;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;
import patoporo.patoporo.client.workers.WorkerRegistry;
import patoporo.patoporo.client.workers.context.RenderContext;


@Mixin(EnchantTableRenderer.class)
public class EnchantTableRendererMixin {


    @Inject(
        method = "extractRenderState(Lnet/minecraft/world/level/block/entity/EnchantingTableBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/EnchantTableRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V",
        at = @At(value = "TAIL"))
    private void saveItem(EnchantingTableBlockEntity blockEntity, EnchantTableRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress, CallbackInfo ci){
        EnchantTableRenderStateDuck duck = (EnchantTableRenderStateDuck) (Object) state;
        var context = new RenderContext(blockEntity, partialTicks, cameraPosition, breakProgress);

        boolean serverHasCET = ((Object) blockEntity instanceof Container);
        if (!serverHasCET){
            context.setItem(Constants.BOOK_STACK);
            return;
        }

        duck.cet$setRenderContext(context);
        var worker =  WorkerRegistry.getWorker(state, blockEntity); // WorkerRegistry.SIMPLE_ITEM_WORKER;
        if (worker != null) {

            worker.extractRenderState(state);
        }

    }


    @Inject(method = "submit(Lnet/minecraft/client/renderer/blockentity/state/EnchantTableRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V",
            at = @At(
                    value = "HEAD"),
        cancellable = true)
    private void cet$swapItem(EnchantTableRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera, CallbackInfo ci){
        var worker = WorkerRegistry.getWorker(state); //WorkerRegistry.SIMPLE_ITEM_WORKER;

        if (worker == null){
            ci.cancel();
            return;
        }
        worker.render(state, poseStack, submitNodeCollector, camera);

        if (worker.shouldRenderBook()){
            return;
        }
        ci.cancel();
    }
}
