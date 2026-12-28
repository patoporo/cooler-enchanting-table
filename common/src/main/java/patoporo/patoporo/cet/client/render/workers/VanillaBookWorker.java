package patoporo.patoporo.cet.client.render.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.item.Items;
import patoporo.patoporo.cet.client.config.CETConfigs;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;

public class VanillaBookWorker extends ModelWorker{
    @Override
    public boolean isValid(EnchantTableRenderState state) {
        var item = ((EnchantTableRenderStateDuck)state).cet$getRenderContext().getItem();
        boolean itemIsBook = item.is(Items.BOOK) && CETConfigs.getInstance().renderBookAsModel();
        boolean configIsEnabled = item.isEmpty() && super.shouldRenderBook();
        return itemIsBook || configIsEnabled;
    }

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
