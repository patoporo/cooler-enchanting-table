package patoporo.patoporo.cet.mixin.client;

import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;
import patoporo.patoporo.cet.client.render.workers.context.RenderContext;

@Mixin(EnchantTableRenderState.class)
public class EnchantTableRenderStateMixin implements EnchantTableRenderStateDuck {
    @Unique
    private RenderContext cet$renderContext;

    @Override
    public RenderContext cet$getRenderContext() {
        return cet$renderContext;
    }

    @Override
    public void cet$setRenderContext(RenderContext context) {
        cet$renderContext = context;
    }
}
