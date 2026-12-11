package com.melodiccougar7.immersivefixes.helper;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class MasterBlockUpdate {

    private MasterBlockUpdate() {}

    public static void mark(TileEntityMultiblockPart<?> master, IBlockState newState) {
        World world = master.getWorld();
        if(world.isRemote||newState!=null) {
            master.markContainingBlockForUpdate(newState);
            return;
        }
        BlockPos pos = master.getPos();
        IBlockState state = world.getBlockState(pos);
        world.notifyBlockUpdate(pos, state, state, 3);
        INeighborNotifyTile stamp = (INeighborNotifyTile)master;
        long tick = world.getTotalWorldTime();
        if(stamp.immersivefixes$getNeighborTick()==tick) { return; }
        stamp.immersivefixes$setNeighborTick(tick);
        world.notifyNeighborsOfStateChange(pos, state.getBlock(), true);
    }

    public interface INeighborNotifyTile {
        long immersivefixes$getNeighborTick();
        void immersivefixes$setNeighborTick(long tick);
    }
}
