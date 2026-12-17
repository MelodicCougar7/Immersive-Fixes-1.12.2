package com.melodiccougar7.immersivefixes.mixin;

import com.melodiccougar7.immersivefixes.helper.ArcFurnaceRecipeMemo;

import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityArcFurnace;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = TileEntityArcFurnace.class, remap = false)
public abstract class TileEntityArcFurnaceMixin {

    @Unique private final ArcFurnaceRecipeMemo immersivefixes$recipeMemo = new ArcFurnaceRecipeMemo();
    @Unique private long immersivefixes$recipeMemoStamp;

    @Redirect(method = "update()V", at = @At(value = "INVOKE", target = "Lblusunrize/immersiveengineering/api/crafting/ArcFurnaceRecipe;findRecipe(Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/NonNullList;)Lblusunrize/immersiveengineering/api/crafting/ArcFurnaceRecipe;", remap = false), remap = true, require = 1)
    private ArcFurnaceRecipe skipKnownMiss(ItemStack input, NonNullList<ItemStack> additives) {
        long now = ((TileEntityArcFurnace)(Object)this).getWorld().getTotalWorldTime();
        if(now>=immersivefixes$recipeMemoStamp+100) { immersivefixes$recipeMemo.clearMisses(); }
        boolean empty = immersivefixes$recipeMemo.isEmpty();
        ArcFurnaceRecipe recipe = immersivefixes$recipeMemo.find(input, additives);
        if(empty&&!immersivefixes$recipeMemo.isEmpty()) { immersivefixes$recipeMemoStamp = now; }
        return recipe;
    }
}
