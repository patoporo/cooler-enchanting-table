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
    public static List<ModelWorker> workers;
    public static final SimpleItemWorker SIMPLE_ITEM_WORKER;
    public static final PlayerModelWorker PLAYER_MODEL_WORKER;
    public static final VanillaBookWorker BOOK_MODEL_WORKER;

    public static @Nullable ModelWorker getWorker(EnchantTableRenderState state) {
        ModelWorker answer = null;
        boolean foundWorker = false;
        for (ModelWorker worker : workers) {
            answer = !foundWorker && worker.isValid(state) ? worker : answer;
            foundWorker = answer != null;
        }

        return answer;
    }

    private static final List<Consumer<BlockEntityRendererProvider.Context>> listeners;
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
        workers = new ArrayList<>();
        listeners = new ArrayList<>();
        registerInitEvent(PlayerModelWorker::init);
        PLAYER_MODEL_WORKER = new PlayerModelWorker();
        BOOK_MODEL_WORKER = new VanillaBookWorker();
        SIMPLE_ITEM_WORKER = new SimpleItemWorker();
    }
}
