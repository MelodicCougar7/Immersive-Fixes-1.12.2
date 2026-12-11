package com.melodiccougar7.immersivefixes.helper;

import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public final class ArcFurnaceRecipeMemo {

    private static final int MAX_MISSES = 12;
    private final List<ItemStack> misses = new ArrayList<>();
    private final List<ItemStack> additives = new ArrayList<>();
    private int recipeCount = -1;

    public ArcFurnaceRecipe find(ItemStack input, NonNullList<ItemStack> currentAdditives) {
        if(recipeCount!=ArcFurnaceRecipe.recipeList.size()||!sameAdditives(currentAdditives)) { reset(currentAdditives); }
        for(ItemStack miss : misses) {
            if(ItemStack.areItemStacksEqual(miss, input)) { return null; }
        }
        ArcFurnaceRecipe recipe = ArcFurnaceRecipe.findRecipe(input, currentAdditives);
        if(recipe==null) {
            if(misses.size()==MAX_MISSES) { misses.clear(); }
            misses.add(input.copy());
        }
        return recipe;
    }

    public void clearMisses() {
        misses.clear();
    }

    public boolean isEmpty() {
        return misses.isEmpty();
    }

    private boolean sameAdditives(NonNullList<ItemStack> currentAdditives) {
        if(currentAdditives.size()!=additives.size()) { return false; }
        for(int i = 0; i < additives.size(); i++) {
            if(!ItemStack.areItemStacksEqual(additives.get(i), currentAdditives.get(i))) { return false; }
        }
        return true;
    }

    private void reset(NonNullList<ItemStack> currentAdditives) {
        misses.clear();
        additives.clear();
        for(ItemStack additive : currentAdditives) { additives.add(additive.copy()); }
        recipeCount = ArcFurnaceRecipe.recipeList.size();
    }
}
