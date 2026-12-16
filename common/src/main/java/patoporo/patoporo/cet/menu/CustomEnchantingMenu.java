package patoporo.patoporo.cet.menu;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import patoporo.patoporo.cet.Constants;
import patoporo.patoporo.cet.mixin.EnchantmentMenuAccessor;
import patoporo.patoporo.cet.util.ImplementedContainer;

public class CustomEnchantingMenu extends EnchantmentMenu {
    public CustomEnchantingMenu(int containerId, Inventory inventory, ContainerLevelAccess access, Container table) {
        super(containerId, inventory, access);
        this.slots.clear();

        ((patoporo.patoporo.cet.mixin.EnchantmentMenuAccessor)this).cet$setEnchantmentSlots(table);
        ((ImplementedContainer) table).setCet$changeFunction(
                () -> {this.slotsChanged(table);});

        this.addSlot(new Slot(table, 0, 15, 47, Slot.Section.INPUT) {
            public int getMaxStackSize() {
                return 1;
            }

            @Override
            public void setChanged() {
                container.setChanged();
            }
        });

        this.addSlot(new Slot(table, 1, 35, 47, Slot.Section.SECOND_INPUT) {
            public boolean mayPlace(final ItemStack itemStack) {
                return itemStack.is(Items.LAPIS_LAZULI);
            }
        });
        this.addStandardInventorySlots(inventory, 8, 84);
        Constants.LOG.info("active");
        if (!table.isEmpty()){
            slotsChanged(table);
        }

    }
}
