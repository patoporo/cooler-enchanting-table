package patoporo.patoporo.client.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;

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
        poseStack.pushPose();
        poseStack.translate(0.5f, 1.15f, 0.5f);
        poseStack.scale(0.5f, 0.6f, 0.5f);

        poseStack.rotate(Axis.YP, -context.getRotation());

        itemState.submit(
                poseStack, submitNodeCollector, context.getLight(), OverlayTexture.NO_OVERLAY, context.getColor()
        );
        poseStack.popPose();

    }

}
