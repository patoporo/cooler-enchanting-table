package patoporo.patoporo.cet;

import patoporo.patoporo.cet.menu.CustomEnchantingMenu;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.EnchantmentMenu;

public class EnchantmentMenuCreator {

    private static final ThreadLocal<Container> TEMP = new ThreadLocal<>();

    public static EnchantmentMenu create(int containerId, Inventory inventory,
                                         ContainerLevelAccess access, Container container) {
        TEMP.set(container);

        try {
            return new CustomEnchantingMenu(containerId, inventory, access, container);
        } finally {
            TEMP.remove();
        }
    }

    public static Container getContainer() {
        return TEMP.get();
    }
}