package com.ultramega.universalgrid.common;

import com.ultramega.universalgrid.common.gui.view.GridTypes;
import com.ultramega.universalgrid.common.interfaces.MixinDisabledSlot;
import com.ultramega.universalgrid.common.packet.c2s.UseUniversalGridOnServerPacket;
import com.ultramega.universalgrid.common.registry.Items;

import com.refinedmods.refinedstorage.common.Platform;
import com.refinedmods.refinedstorage.common.api.support.slotreference.PlayerSlotReference;
import com.refinedmods.refinedstorage.common.support.AbstractBaseContainerMenu;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class ClientUtils {
    private ClientUtils() {
    }

    public static void openGridType(final Player player, final PlayerSlotReference gridSlot, final GridTypes gridType) {
        PlatformProxy.getConfig().getWirelessUniversalGrid().setGridType(gridType);
        Platform.INSTANCE.sendPacketToServer(new UseUniversalGridOnServerPacket(gridSlot.get(player), gridSlot, gridType));
    }

    public static boolean isUniversalGrid(final AbstractBaseContainerMenu menu, @Nullable final Player player) {
        final PlayerSlotReference gridSlot = ((MixinDisabledSlot) menu).universalgrid$getDisabledSlot();
        if (gridSlot != null && player != null) {
            final ItemStack stack = gridSlot.get(player);
            return stack.is(Items.INSTANCE.getWirelessUniversalGrid()) || stack.is(Items.INSTANCE.getCreativeWirelessUniversalGrid());
        }

        return false;
    }
}
