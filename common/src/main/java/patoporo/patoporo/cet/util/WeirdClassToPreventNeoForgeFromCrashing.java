package patoporo.patoporo.cet.util;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class WeirdClassToPreventNeoForgeFromCrashing {
    private static class BookHolder {
        private static final ItemStack BOOK_STACK = new ItemStack(Items.BOOK);
    }

    public static ItemStack getBookStack () {
        return BookHolder.BOOK_STACK;
    }
}