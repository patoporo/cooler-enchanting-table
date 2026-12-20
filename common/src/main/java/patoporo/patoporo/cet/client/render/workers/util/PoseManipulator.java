package patoporo.patoporo.cet.client.render.workers.util;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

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

}
