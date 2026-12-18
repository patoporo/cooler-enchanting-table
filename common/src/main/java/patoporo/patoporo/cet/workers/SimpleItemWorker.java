package patoporo.patoporo.cet.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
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
import org.jspecify.annotations.Nullable;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;
import patoporo.patoporo.cet.util.ImplementedContainer;

public class SimpleItemWorker extends ModelWorker {
    @Override
    public void render(EnchantTableRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        var duck = (EnchantTableRenderStateDuck) (Object) state;

        if (duck.cet$getItem().isEmpty() || duck.getCet$rotation() == null){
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

    }
}
