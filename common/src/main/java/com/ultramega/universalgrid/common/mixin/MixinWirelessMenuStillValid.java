package com.ultramega.universalgrid.common.mixin;

import com.ultramega.universalgrid.common.interfaces.MixinDisabledSlot;
import com.ultramega.universalgrid.common.wirelessuniversalgrid.WirelessUniversalGridItem;

import com.refinedmods.refinedstorage.common.api.support.slotreference.PlayerSlotReference;
import com.refinedmods.refinedstorage.common.autocrafting.monitor.WirelessAutocraftingMonitorContainerMenu;
import com.refinedmods.refinedstorage.common.grid.AbstractGridContainerMenu;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({AbstractGridContainerMenu.class, WirelessAutocraftingMonitorContainerMenu.class})
public abstract class MixinWirelessMenuStillValid {
    @ModifyReturnValue(method = "stillValid", at = @At("RETURN"))
    private boolean universalgrid$staysOpenWithUniversalGrid(final boolean original, final Player player) {
        if (original) {
            return true;
        }
        final PlayerSlotReference gridSlot = ((MixinDisabledSlot) this).universalgrid$getDisabledSlot();
        return gridSlot != null && gridSlot.get(player).getItem() instanceof WirelessUniversalGridItem;
    }
}
