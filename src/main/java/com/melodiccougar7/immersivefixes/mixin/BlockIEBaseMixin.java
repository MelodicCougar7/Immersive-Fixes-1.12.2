package com.melodiccougar7.immersivefixes.mixin;

import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import javax.annotation.Nullable;
import java.util.IdentityHashMap;
import java.util.Map;

@Mixin(BlockIEBase.class)
public abstract class BlockIEBaseMixin extends Block {

    @Shadow(remap = false) @Final public PropertyEnum<?> property;

    @Unique private volatile Map<IBlockState, Integer> immersivefixes$metaCache;

    protected BlockIEBaseMixin() { super(Material.AIR); }

    /**
     * @author tgstyle
     * @reason Cache the meta per block state, since PropertyEnum.hashCode is recomputed on every getValue
     */
    @Overwrite
    public int getMetaFromState(@Nullable IBlockState state) {
        Map<IBlockState, Integer> cache = immersivefixes$metaCache;
        if(cache==null) { cache = immersivefixes$buildMetaCache(); }
        if(cache!=null) {
            Integer meta = cache.get(state);
            if(meta!=null) { return meta; }
        }
        if(state==null||!this.equals(state.getBlock())) { return 0; }
        return ((BlockIEBase.IBlockEnum)state.getValue(property)).getMeta();
    }

    @Unique
    private Map<IBlockState, Integer> immersivefixes$buildMetaCache() {
        if(property==null) { return null; }
        Map<IBlockState, Integer> cache = new IdentityHashMap<>();
        for(IBlockState valid : getBlockState().getValidStates()) { cache.put(valid, ((BlockIEBase.IBlockEnum)valid.getValue(property)).getMeta()); }
        immersivefixes$metaCache = cache;
        return cache;
    }
}
