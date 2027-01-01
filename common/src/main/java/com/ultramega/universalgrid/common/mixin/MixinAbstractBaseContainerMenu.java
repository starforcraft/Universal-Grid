package com.ultramega.universalgrid.common.mixin;

import com.ultramega.universalgrid.common.ClientUtils;
import com.ultramega.universalgrid.common.gui.view.GridTypes;
import com.ultramega.universalgrid.common.interfaces.MixinDisabledSlot;
import com.ultramega.universalgrid.common.interfaces.MixinGridType;

import com.refinedmods.refinedstorage.common.api.support.slotreference.PlayerSlotReference;
import com.refinedmods.refinedstorage.common.autocrafting.monitor.WirelessAutocraftingMonitorContainerMenu;
import com.refinedmods.refinedstorage.common.support.AbstractBaseContainerMenu;
import com.refinedmods.refinedstorage.quartzarsenal.common.wirelesscraftinggrid.WirelessCraftingGridContainerMenu;
import com.refinedmods.refinedstorage.quartzarsenal.common.wirelesspatterngrid.WirelessPatternGridContainerMenu;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(AbstractBaseContainerMenu.class)
public abstract class MixinAbstractBaseContainerMenu extends AbstractContainerMenu implements MixinDisabledSlot, MixinGridType {
    @Shadow(remap = false)
    @Nullable
    protected PlayerSlotReference disabledSlot;

    protected MixinAbstractBaseContainerMenu(@Nullable final MenuType<?> menuType, final int containerId) {
        super(menuType, containerId);
    }

    @Unique
    @Nullable
    @Override
    public PlayerSlotReference universalgrid$getDisabledSlot() {
        return this.disabledSlot;
    }

    @Override
    public void universalgrid$setDisabledSlot(final PlayerSlotReference slotReference) {
        this.disabledSlot = slotReference;
    }

    @Unique
    @Override
    public GridTypes universalgrid$getGridType() {
        // Derived from the opened menu instead of the config, as the config already changes before the new screen is opened
        final Object menu = this;
        if (menu instanceof WirelessCraftingGridContainerMenu) {
            return GridTypes.WIRELESS_CRAFTING_GRID;
        }
        if (menu instanceof WirelessPatternGridContainerMenu) {
            return GridTypes.WIRELESS_PATTERN_GRID;
        }
        if (menu instanceof WirelessAutocraftingMonitorContainerMenu) {
            return GridTypes.WIRELESS_AUTOCRAFTING_MONITOR;
        }
        return GridTypes.WIRELESS_GRID;
    }

    @Unique
    @Override
    public void universalgrid$setGridType(final GridTypes gridType, @Nullable final Player player) {
        if (player != null && player.level().isClientSide() && this.disabledSlot != null) {
            ClientUtils.openGridType(player, this.disabledSlot, gridType);
        }
    }
}
