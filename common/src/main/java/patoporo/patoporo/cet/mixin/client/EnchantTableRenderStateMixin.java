package patoporo.patoporo.cet.mixin.client;

import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;
import patoporo.patoporo.cet.workers.ModelWorker;

@Mixin(EnchantTableRenderState.class)
public class EnchantTableRenderStateMixin implements EnchantTableRenderStateDuck {
    @Unique
    private Float cet$rotation;
    @Unique
    private ItemStack cet$item;
    @Unique
    private int cet$light;
    @Unique
    private ModelWorker cet$worker;


    public void setCet$rotation(Float cet$rotation) {
        this.cet$rotation = cet$rotation;
    }

    public Float getCet$rotation() {
        return cet$rotation;
    }

    public ItemStack cet$getItem() {
        return cet$item;
    }

    @Override
    public void cet$setLight(Level level, BlockPos pos) {
        int bLight = level.getBrightness(LightLayer.BLOCK, pos);
        int sLight = level.getBrightness(LightLayer.SKY, pos);
        cet$light = LightCoordsUtil.pack(bLight, sLight);
    }

    @Override
    public int cet$getLight() {
        return cet$light;
    }

    @Override
    public void cet$calculateColor(RandomSource random) {
        if (cet$item == null){
            return;
        }
        if (!cet$item.isEnchanted()){
            return;
        }

    }

    public void cet$setItem(ItemStack item) {
        this.cet$item = item;
    }

    public int getCet$targetColor() {

        if (!cet$item.isEnchanted()) {
            return 0;
        }
        short cet$alpha = 255;
        short cet$red = 158;
        short cet$green = 164;
        short cet$blue = 255;

        return (cet$alpha << 24) | (cet$red << 16) | (cet$green << 8) | cet$blue;
    }
}
