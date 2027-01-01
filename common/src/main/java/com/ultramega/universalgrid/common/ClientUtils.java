package com.ultramega.universalgrid.common;

import com.ultramega.universalgrid.common.gui.view.GridTypes;
import com.ultramega.universalgrid.common.interfaces.MixinDisabledSlot;
import com.ultramega.universalgrid.common.packet.c2s.UseUniversalGridOnServerPacket;
import com.ultramega.universalgrid.common.registry.Items;

import com.refinedmods.refinedstorage.common.Platform;
import com.refinedmods.refinedstorage.common.api.support.slotreference.PlayerSlotReference;
import com.refinedmods.refinedstorage.common.autocrafting.monitor.AutocraftingMonitorScreen;
import com.refinedmods.refinedstorage.common.grid.screen.AbstractGridScreen;
import com.refinedmods.refinedstorage.common.support.AbstractBaseContainerMenu;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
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

    public static boolean hasGridTabs(final AbstractContainerScreen<?> screen) {
        // Other screens can share the menu of the grid without having any tabs, like the one to save a grid filter
        return (screen instanceof AbstractGridScreen || screen instanceof AutocraftingMonitorScreen)
            && screen.getMenu() instanceof AbstractBaseContainerMenu containerMenu
            && isUniversalGrid(containerMenu, Minecraft.getInstance().player);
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
