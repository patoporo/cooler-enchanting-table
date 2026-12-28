package patoporo.patoporo.cet.client.render.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.Items;
import patoporo.patoporo.cet.client.config.CETConfigs;
import patoporo.patoporo.cet.client.render.context.RenderContext;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;
import patoporo.patoporo.cet.util.ImplementedContainer;

public class SimpleItemWorker extends ModelWorker {
    private final float spinSpeed = (float) (Math.PI*2 / 80);

    @Override
    public boolean isValid(EnchantTableRenderState state) {
        var item = ((EnchantTableRenderStateDuck)state).cet$getRenderContext().getItem();
        boolean hasItem = !item.isEmpty();
        boolean rendersBook = item.is(Items.BOOK) && !CETConfigs.getInstance().renderBookAsModel();

        return CETConfigs.getInstance().isItemWorkerActive() && (hasItem || rendersBook);
    }

    @Override
    protected void customRenderState(RenderContext context, EnchantTableRenderState state) {
        context.setCurrency(((ImplementedContainer)context.blockEntity).getItem(1));
    }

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

        CETConfigs.getInstance().getItemRotationOption().getFunction().rotate(poseStack, state, 0.5f, 0.6f, 0.5f);

        itemState.submit(
                poseStack, submitNodeCollector, context.getLight(), OverlayTexture.NO_OVERLAY, context.getColor()
        );
        if (!CETConfigs.getInstance().isRenderCurrency()) {
            poseStack.popPose();
            return;
        }


        var count = Math.min(context.getCurrency().getCount(), 3);
        float angle = (float) (2*Math.PI/count);

        var currencyState = new ItemStackRenderState();
        Minecraft.getInstance().getItemModelResolver().updateForTopItem(
                currencyState, context.getCurrency(), ItemDisplayContext.GUI, null, null, 0
        );

        poseStack.rotate(Axis.YP, (float) (Math.PI/90));
        poseStack.translate(-0.5f, 0, -0.5f);
        for (int i = 0; i < count; i++) {

            float x = (float) (1*Math.sin(i*angle+Math.PI/4));
            float z = (float) (1*Math.cos(i*angle+Math.PI/4));

            poseStack.translate(0.5f+x, 0, 0.5f+z);

            currencyState.submit(poseStack, submitNodeCollector, context.getLight(), OverlayTexture.NO_OVERLAY, 0);

            poseStack.translate(-(0.5f+x), 0, -(0.5f+z));


        }
        poseStack.popPose();


    }
}
