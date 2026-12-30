package com.ultramega.universalgrid.common.mixin;

import com.ultramega.universalgrid.common.interfaces.MixinDisabledSlot;
import com.ultramega.universalgrid.common.wirelessuniversalgrid.WirelessUniversalGridItem;

import com.refinedmods.refinedstorage.common.api.support.slotreference.SlotReference;
import com.refinedmods.refinedstorage.common.autocrafting.monitor.WirelessAutocraftingMonitorContainerMenu;
import com.refinedmods.refinedstorage.common.grid.AbstractGridContainerMenu;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Since v2.0.15 Refined Storage closes the menu if its own item isn't in the slot anymore, which is never the case for a Universal Grid.
 */
@Mixin({AbstractGridContainerMenu.class, WirelessAutocraftingMonitorContainerMenu.class})
public abstract class MixinWirelessMenuStillValid {
    @ModifyReturnValue(method = "stillValid", at = @At("RETURN"))
    private boolean universalgrid$staysOpenWithUniversalGrid(final boolean original, final Player player) {
        if (original) {
            return true;
        }
        final SlotReference gridSlot = ((MixinDisabledSlot) this).universalgrid$getDisabledSlot();
        return gridSlot != null && gridSlot.resolve(player).filter(stack -> stack.getItem() instanceof WirelessUniversalGridItem).isPresent();
    }
}
