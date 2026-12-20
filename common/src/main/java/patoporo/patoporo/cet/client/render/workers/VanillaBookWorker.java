package patoporo.patoporo.cet.client.render.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public class VanillaBookWorker extends ModelWorker{
    @Override
    public boolean shouldRenderBook() {
        return true;
    }

    @Override
    public void extractRenderState(EnchantTableRenderState state) {

    }

    @Override
    public void render(EnchantTableRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {

    }


}
