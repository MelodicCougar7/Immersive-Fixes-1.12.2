package com.melodiccougar7.immersivefixes.mixin;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart.MultiblockFluidWrapper;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = MultiblockFluidWrapper.class, remap = false)
public abstract class MultiblockFluidWrapperMixin {

    @Redirect(method = "fill(Lnet/minecraftforge/fluids/FluidStack;Z)I", at = @At(value = "INVOKE", target = "Lblusunrize/immersiveengineering/common/blocks/TileEntityMultiblockPart;updateMasterBlock(Lnet/minecraft/block/state/IBlockState;Z)V", remap = false), require = 1)
    private void updateOnRealFill(TileEntityMultiblockPart<?> part, IBlockState state, boolean blockUpdate, FluidStack resource, boolean doFill) {
        if(doFill) { part.updateMasterBlock(state, blockUpdate); }
    }

    @Redirect(method = "drain(Lnet/minecraftforge/fluids/FluidStack;Z)Lnet/minecraftforge/fluids/FluidStack;", at = @At(value = "INVOKE", target = "Lblusunrize/immersiveengineering/common/blocks/TileEntityMultiblockPart;updateMasterBlock(Lnet/minecraft/block/state/IBlockState;Z)V", remap = false), require = 1)
    private void updateOnRealDrain(TileEntityMultiblockPart<?> part, IBlockState state, boolean blockUpdate, FluidStack resource, boolean doDrain) {
        if(doDrain) { part.updateMasterBlock(state, blockUpdate); }
    }

    @Redirect(method = "drain(IZ)Lnet/minecraftforge/fluids/FluidStack;", at = @At(value = "INVOKE", target = "Lblusunrize/immersiveengineering/common/blocks/TileEntityMultiblockPart;updateMasterBlock(Lnet/minecraft/block/state/IBlockState;Z)V", remap = false), require = 1)
    private void updateOnRealDrainAmount(TileEntityMultiblockPart<?> part, IBlockState state, boolean blockUpdate, int maxDrain, boolean doDrain) {
        if(doDrain) { part.updateMasterBlock(state, blockUpdate); }
    }
}
