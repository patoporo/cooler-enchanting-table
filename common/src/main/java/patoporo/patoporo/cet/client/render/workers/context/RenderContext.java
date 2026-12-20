package patoporo.patoporo.cet.client.render.workers.context;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.EnchantingTableBlockEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class RenderContext {
    private ItemStack item;
    private float rotation;
    private int light;
    public @Nullable EntityRenderState entityRenderState;

    public final EnchantingTableBlockEntity blockEntity;
    public final float partialTicks;
    public final Vec3 cameraPosition;
    public final ModelFeatureRenderer.CrumblingOverlay breakProgress;

    public RenderContext(EnchantingTableBlockEntity blockEntity, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.CrumblingOverlay breakProgress) {
        this.blockEntity = blockEntity;
        this.partialTicks = partialTicks;
        this.cameraPosition = cameraPosition;
        this.breakProgress = breakProgress;
    }

    public ItemStack getItem() {
        return item;
    }

    public void setItem(ItemStack item) {
        this.item = item;
    }

    public float getRotation() {
        return rotation;
    }

    public void setRotation(float rotation) {
        this.rotation = rotation;
    }

    public int getLight() {
        return light;
    }

    public void setLight(Level level, BlockPos pos) {
        int bLight = level.getBrightness(LightLayer.BLOCK, pos);
        int sLight = level.getBrightness(LightLayer.SKY, pos);
        light = LightCoordsUtil.pack(bLight, sLight);
    }

    public int getColor() {
        if (!item.isEnchanted()) {
            return 0;
        }
        short cet$alpha = 255;
        short cet$red = 158;
        short cet$green = 164;
        short cet$blue = 255;

        return (cet$alpha << 24) | (cet$red << 16) | (cet$green << 8) | cet$blue;
    }

}
