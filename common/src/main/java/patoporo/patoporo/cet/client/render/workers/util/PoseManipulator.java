package patoporo.patoporo.cet.client.render.workers.util;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.blockentity.EnchantTableRenderer;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import patoporo.patoporo.cet.Constants;
import patoporo.patoporo.cet.client.config.CETConfigs;
import patoporo.patoporo.cet.client.config.ItemRotationMode;
import patoporo.patoporo.cet.client.render.workers.ModelWorker;
import patoporo.patoporo.cet.client.render.workers.WorkerRegistry;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class PoseManipulator {
    public static void rotateHorizontal(PoseStack poseStack, float rotation, float scale){
        rotateHorizontal(poseStack, rotation, scale, scale, scale);
    }

    public static void rotateHorizontal(PoseStack poseStack, float rotation, float scalex, float scaley, float scalez){
        poseStack.pushPose();
        poseStack.translate(0.5f, 1.15f, 0.5f);
        poseStack.scale(scalex, scaley, scalez);

        poseStack.rotate(Axis.YP, rotation);
    }

    private static final float angle = (float) (Math.PI*2 / 80);
    public static void spin(PoseStack poseStack, EnchantTableRenderState state, float scalex, float scaley, float scalez){
        float rotation = angle * state.time;
        rotateHorizontal(poseStack, rotation, scalex, scaley, scalez);
    }

    public static void followCamera(PoseStack poseStack, EnchantTableRenderState state, float scalex, float scaley, float scalez){
        float rotation = ((EnchantTableRenderStateDuck) state).cet$getRenderContext().getRotation();
        rotateHorizontal(poseStack, -rotation, scalex, scaley, scalez);
    }
}
