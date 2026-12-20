package patoporo.patoporo.cet.client.render.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;
import patoporo.patoporo.cet.client.render.workers.util.PoseManipulator;

public class SimpleItemWorker extends ModelWorker {
    @Override
    public void render(EnchantTableRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        var duck = (EnchantTableRenderStateDuck) (Object) state;
        var context = duck.cet$getRenderContext();


        if (context.getItem().isEmpty()){
            return;
        }
        var itemState = new ItemStackRenderState();

        Minecraft.getInstance().getItemModelResolver().updateForTopItem(
                itemState, context.getItem(), ItemDisplayContext.GUI, null, null, 0
        );

        PoseManipulator.rotateHorizontal(poseStack, -context.getRotation(), 0.5f, 0.6f, 0.5f);

        itemState.submit(
                poseStack, submitNodeCollector, context.getLight(), OverlayTexture.NO_OVERLAY, context.getColor()
        );
        poseStack.popPose();

    }

}
