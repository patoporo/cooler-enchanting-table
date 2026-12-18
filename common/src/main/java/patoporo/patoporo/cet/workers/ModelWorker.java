package patoporo.patoporo.cet.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;
import patoporo.patoporo.cet.util.ImplementedContainer;

public abstract class ModelWorker {

    public void extractRenderState(EnchantingTableBlockEntity blockEntity, EnchantTableRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress){
        EnchantTableRenderStateDuck duck = (EnchantTableRenderStateDuck) (Object) state;

        duck.cet$setItem(((ImplementedContainer) (Object) blockEntity).getItem(0));

        if (blockEntity.getLevel() == null) {
            return;

        }
        duck.cet$setLight(blockEntity.getLevel(), blockEntity.getBlockPos());
        duck.cet$calculateColor(blockEntity.getLevel().getRandom());

        double a = (- cameraPosition.x() + (blockEntity.getBlockPos().getX() + 0.5F));
        double b = (- cameraPosition.z() + (blockEntity.getBlockPos().getZ() + 0.5F));

        duck.setCet$rotation((float) (Math.atan2(b, a) + Math.toRadians(90)));

        this.customRenderState(blockEntity, state, partialTicks, cameraPosition, breakProgress);
    }

    public boolean shouldRenderBook(){
        return false;
    }


    protected void customRenderState(EnchantingTableBlockEntity blockEntity, EnchantTableRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {

    }



    public abstract void render(EnchantTableRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera);

}
