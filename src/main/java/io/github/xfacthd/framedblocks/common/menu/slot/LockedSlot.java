package io.github.xfacthd.framedblocks.common.menu.slot;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class LockedSlot extends Slot {
    public LockedSlot(Container container, int slot, int x, int y, Slot.Section section) {
        super(container, slot, x, y, section);
    }

    @Override
    public boolean mayPickup(Player player) {
        return false;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return false;
    }
}
