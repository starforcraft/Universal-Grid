package com.ultramega.universalgrid.common.mixin;

import com.ultramega.universalgrid.common.interfaces.MixinKeepScreenOpen;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerPlayer.class)
public class MixinServerPlayer implements MixinKeepScreenOpen {
    @Unique
    private boolean universalgrid$keepScreenOpen;

    @Override
    public void universalgrid$setKeepScreenOpen(final boolean keepScreenOpen) {
        this.universalgrid$keepScreenOpen = keepScreenOpen;
    }

    // Only the packet is skipped, the old menu is still cleaned up on the server.
    // Without the packet the client replaces the old screen directly, instead of returning to the game in between.
    @WrapWithCondition(method = "closeContainer",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;send(Lnet/minecraft/network/protocol/Packet;)V"
        ))
    private boolean universalgrid$shouldSendClosePacket(final ServerGamePacketListenerImpl connection, final Packet<?> packet) {
        return !this.universalgrid$keepScreenOpen;
    }
}
