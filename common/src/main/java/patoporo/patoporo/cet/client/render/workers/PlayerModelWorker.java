package patoporo.patoporo.cet.client.render.workers;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.EnchantTableRenderState;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ResolvableProfile;
import org.jetbrains.annotations.NotNull;
import patoporo.patoporo.cet.client.config.CETConfigs;
import patoporo.patoporo.cet.client.render.states.CustomAvatarRenderState;
import patoporo.patoporo.cet.client.render.context.RenderContext;
import patoporo.patoporo.cet.client.render.workers.util.PoseManipulator;
import patoporo.patoporo.cet.util.EnchantTableRenderStateDuck;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PlayerModelWorker extends ModelWorker{
    public static PlayerSkinRenderCache skinCache;
    public static String DEFAULT_SKIN = "flarom";
    private static final Pattern pattern = Pattern.compile("Player:([_a-z0-9]+)", Pattern.CASE_INSENSITIVE);

    public static ResolvableProfile rp = ResolvableProfile.createUnresolved(DEFAULT_SKIN);

    public static void init(BlockEntityRendererProvider.Context context){
        skinCache = context.playerSkinRenderCache();
    }

    public boolean isValid(EnchantTableRenderState state){
        var duck = (EnchantTableRenderStateDuck) state;
        var item = duck.cet$getRenderContext().getItem();

        return CETConfigs.getInstance().isPlayerModelWorkerActive() && matchesRegex(item);
    }

    private boolean matchesRegex(@NotNull ItemStack item){
        return pattern.matcher(item.getHoverName().getString()).matches();
    }

    @Override
    protected void customRenderState(RenderContext context, EnchantTableRenderState state) {

        var avatar = new CustomAvatarRenderState();
        ItemStack itemStack = context.getItem();
        var s = itemStack.getHoverName().getString();

        String name = DEFAULT_SKIN;

        Matcher matcher = pattern.matcher(s);

        if (matcher.matches()) {
            name = matcher.group(1);
        }

        avatar.profile = ResolvableProfile.createUnresolved(name);

        if (skinCache != null) {
            avatar.skin = skinCache.getOrDefault(rp).playerSkin();
        }

        context.entityRenderState = avatar;
    }

    @Override
    public void render(EnchantTableRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        var context = ((EnchantTableRenderStateDuck) state).cet$getRenderContext();
        var avatar = (CustomAvatarRenderState) context.entityRenderState;
        if (avatar == null){
            return;
        }
        AvatarRenderer<?> playerRenderer = Minecraft.getInstance().getEntityRenderDispatcher().getRenderer(avatar);

        avatar.skin = skinCache.getOrDefault(avatar.profile).playerSkin();
        PoseManipulator.rotateHorizontal(poseStack, -context.getRotation(), 0.9f);

        playerRenderer.submit(avatar, poseStack, submitNodeCollector, camera);
        poseStack.popPose();
    }
}
