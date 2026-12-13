package patoporo.patoporo.cet.client;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public interface EnchantTableRenderStateDuck {
    void setCet$rotation(Float rotation);
    Float getCet$rotation();
    void cet$setItem(ItemStack item);
    ItemStack cet$getItem();
    void cet$setLight(Level level, BlockPos pos);
    int cet$getLight();

    void cet$calculateColor(RandomSource random);
    int getCet$targetColor();
}