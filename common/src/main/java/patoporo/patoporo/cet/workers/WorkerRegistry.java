package patoporo.patoporo.cet.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import org.jetbrains.annotations.Nullable;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;
import patoporo.patoporo.cet.util.ImplementedContainer;

import java.util.function.Supplier;

public class WorkerRegistry {
    public static final SimpleItemWorker SIMPLE_ITEM_WORKER = new SimpleItemWorker();
    public static final ModelWorker DEFAULT_WORKER = new ModelWorker() {
        @Override
        public void render(EnchantTableRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
            return;
        }
    };

    public static @Nullable ModelWorker getWorker(EnchantTableRenderState state) {
        var duck = (EnchantTableRenderStateDuck) state;

        if (duck.cet$getItem() == null || duck.cet$getItem().isEmpty()) {
            return null;
        }

        return SIMPLE_ITEM_WORKER;


    }

    public static @Nullable ModelWorker getWorker(EnchantTableRenderState state, EnchantingTableBlockEntity blockEntity) {
        var worker = getWorker(state);
        if (worker != null){
            return worker;
        }

        if (((ImplementedContainer) blockEntity).getItem(0).isEmpty()) {
            return null;
        }
        return SIMPLE_ITEM_WORKER;
    }
}
