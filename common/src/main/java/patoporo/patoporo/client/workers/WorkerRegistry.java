package patoporo.patoporo.client.workers;

import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import org.jetbrains.annotations.Nullable;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;
import patoporo.patoporo.cet.util.ImplementedContainer;

public class WorkerRegistry {
    public static final SimpleItemWorker SIMPLE_ITEM_WORKER = new SimpleItemWorker();

    public static @Nullable ModelWorker getWorker(EnchantTableRenderState state) {
        var duck = (EnchantTableRenderStateDuck) state;
        var context = duck.cet$getRenderContext();
        var item = context.getItem();

        if (item == null || item.isEmpty()) {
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
