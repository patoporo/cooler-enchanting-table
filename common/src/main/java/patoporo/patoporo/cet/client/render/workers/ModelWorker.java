package patoporo.patoporo.cet.client.render.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import patoporo.patoporo.cet.client.config.CETConfigs;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;
import patoporo.patoporo.cet.client.render.context.RenderContext;

public abstract class ModelWorker {
    protected ModelWorker(){
        WorkerRegistry.workers.add(this);
    }

    public boolean isValid(EnchantTableRenderState state){
        return false;
    }
    public void extractRenderState(EnchantTableRenderState state) {
        EnchantTableRenderStateDuck duck = (EnchantTableRenderStateDuck) (Object) state;
        var context = duck.cet$getRenderContext();
        var blockEntity = context.blockEntity;
        var cameraPosition = context.cameraPosition;


        if (blockEntity.getLevel() == null) {
            return;

        }
        context.setLight(blockEntity.getLevel(), blockEntity.getBlockPos());

        double a = (- cameraPosition.x() + (blockEntity.getBlockPos().getX() + 0.5F));
        double b = (- cameraPosition.z() + (blockEntity.getBlockPos().getZ() + 0.5F));

        context.setRotation((float) (Math.atan2(b, a) + Math.toRadians(90)));

        this.customRenderState(context, state);
    }

    public boolean shouldRenderBook(){
        return CETConfigs.getInstance().renderBookByDefault();
    }


    protected void customRenderState(RenderContext context, EnchantTableRenderState state) {

    }

    public abstract void render(EnchantTableRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera);

}
