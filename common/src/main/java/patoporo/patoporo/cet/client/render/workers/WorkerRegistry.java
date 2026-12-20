package patoporo.patoporo.cet.client.render.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Nullable;
import patoporo.patoporo.cet.Constants;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class WorkerRegistry {
    public static final SimpleItemWorker SIMPLE_ITEM_WORKER = new SimpleItemWorker();
    public static final PlayerModelWorker PLAYER_MODEL_WORKER = new PlayerModelWorker();
    public static final ModelWorker BOOK_MODEL_WORKER = new ModelWorker() {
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
    };

    public static @Nullable ModelWorker getWorker(EnchantTableRenderState state) {
        var duck = (EnchantTableRenderStateDuck) state;
        var context = duck.cet$getRenderContext();
        var item = context.getItem();

        if (item == null || item.isEmpty()) {
            return null;
        }
        if (item.is(Items.BOOK)) {
            return BOOK_MODEL_WORKER;
        }

        if (PLAYER_MODEL_WORKER.isValid(state)) {
            return PLAYER_MODEL_WORKER;
        }

        return SIMPLE_ITEM_WORKER;
    }

    private static final List<Consumer<BlockEntityRendererProvider.Context>> listeners = new ArrayList<>();

    public static void registerInitEvent(Consumer<BlockEntityRendererProvider.Context> listener){
        listeners.add(listener);
    }
    public static void listen(BlockEntityRendererProvider.Context context){
        for (Consumer<BlockEntityRendererProvider.Context> listener : listeners) {
            listener.accept(context);
        }
    }
    static
    {
        registerInitEvent(PlayerModelWorker::init);
    }
}
