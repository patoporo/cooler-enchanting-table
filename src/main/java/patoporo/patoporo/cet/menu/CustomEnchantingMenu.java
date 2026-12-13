package patoporo.patoporo.cet.menu;

import patoporo.patoporo.cet.ImplementedContainer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class CustomEnchantingMenu extends EnchantmentMenu {
    public CustomEnchantingMenu(int containerId, Inventory inventory, ContainerLevelAccess access, Container table) {
        super(containerId, inventory, access);
        this.slots.clear();
        this.enchantSlots = table;
        ((ImplementedContainer) enchantSlots).setCet$changeFunction(
                () -> {this.slotsChanged(table);});

        this.addSlot(new Slot(this.enchantSlots, 0, 15, 47) {
            public int getMaxStackSize() {
                return 1;
            }

            @Override
            public void setChanged() {
                container.setChanged();
            }
        });

        this.addSlot(new Slot(this.enchantSlots, 1, 35, 47) {
            public boolean mayPlace(final ItemStack itemStack) {
                return itemStack.is(Items.LAPIS_LAZULI);
            }
        });
        this.addStandardInventorySlots(inventory, 8, 84);
        if (!table.isEmpty()){
            slotsChanged(table);
        }
    }
}
