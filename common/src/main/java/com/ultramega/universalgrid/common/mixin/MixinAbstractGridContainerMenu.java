package com.ultramega.universalgrid.common.mixin;

import com.ultramega.universalgrid.common.ClientUtils;
import com.ultramega.universalgrid.common.GridSearchText;
import com.ultramega.universalgrid.common.PlatformProxy;

import com.refinedmods.refinedstorage.common.grid.AbstractGridContainerMenu;
import com.refinedmods.refinedstorage.common.grid.GridSearchField;
import com.refinedmods.refinedstorage.common.support.containermenu.AbstractResourceContainerMenu;

import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.MenuType;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractGridContainerMenu.class)
public abstract class MixinAbstractGridContainerMenu extends AbstractResourceContainerMenu {
    protected MixinAbstractGridContainerMenu(@Nullable final MenuType<?> type, final int syncId) {
        super(type, syncId);
    }

    @Inject(method = "setSearchField", at = @At("TAIL"))
    private void keepSearchText(final GridSearchField searchField, final CallbackInfo ci) {
        if (PlatformProxy.getConfig().getWirelessUniversalGrid().isKeepSearchText()
            && ClientUtils.isUniversalGrid(this, Minecraft.getInstance().player)) {
            GridSearchText.attach(searchField);
        }
    }
}
