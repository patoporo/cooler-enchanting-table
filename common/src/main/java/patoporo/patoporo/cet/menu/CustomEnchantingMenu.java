package patoporo.patoporo.cet.menu;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import patoporo.patoporo.cet.mixin.EnchantmentMenuAccessor;
import patoporo.patoporo.cet.util.ImplementedContainer;

public class CustomEnchantingMenu extends EnchantmentMenu {
    private final Container table;

    public CustomEnchantingMenu(int containerId, Inventory inventory, ContainerLevelAccess access, Container table) {
        super(containerId, inventory, access);
        this.slots.clear();

        this.table = table;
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
                return itemStack.getMaxStackSize() >= 3;
            }
        });
        this.addStandardInventorySlots(inventory, 8, 84);
        if (!table.isEmpty()){
            slotsChanged(table);
        }
    }

    @Override
    public boolean clickMenuButton(Player player, int buttonId) {
        boolean currencyIsLapis = ((EnchantmentMenuAccessor) this).cet$getEnchantmentSlots().getItem(1).is(Items.LAPIS_LAZULI);
        if (!currencyIsLapis && !player.hasInfiniteMaterials()){
            return false;
        }
        return super.clickMenuButton(player, buttonId);
    }
}
