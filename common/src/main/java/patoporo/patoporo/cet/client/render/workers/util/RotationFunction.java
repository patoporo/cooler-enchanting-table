package patoporo.patoporo.cet.client.render.workers.util;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;

@FunctionalInterface
public interface RotationFunction {
    void rotate(PoseStack poseStack, EnchantTableRenderState state, float scalex, float scaley, float scalez);
}
