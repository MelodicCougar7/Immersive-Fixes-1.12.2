package com.melodiccougar7.immersivefixes.mixin;

import com.melodiccougar7.immersivefixes.helper.MasterBlockUpdate;
import com.melodiccougar7.immersivefixes.helper.MasterBlockUpdate.INeighborNotifyTile;

import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraft.block.state.IBlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = TileEntityMultiblockPart.class, remap = false)
public abstract class TileEntityMultiblockPartMixin extends TileEntityIEBase implements INeighborNotifyTile {

    @Unique private long immersivefixes$neighborTick = -1;

    @Override public long immersivefixes$getNeighborTick() { return immersivefixes$neighborTick; }

    @Override public void immersivefixes$setNeighborTick(long tick) { immersivefixes$neighborTick = tick; }

    @Redirect(method = "updateMasterBlock(Lnet/minecraft/block/state/IBlockState;Z)V", at = @At(value = "INVOKE", target = "Lblusunrize/immersiveengineering/common/blocks/TileEntityMultiblockPart;markContainingBlockForUpdate(Lnet/minecraft/block/state/IBlockState;)V", remap = false), require = 1)
    private void notifyNeighborsOncePerTick(TileEntityMultiblockPart<?> master, IBlockState newState) { MasterBlockUpdate.mark(master, newState); }
}
