package cn.ncw.blue_archive_music.datagen;

import cn.ncw.blue_archive_music.BAMusic;
import cn.ncw.blue_archive_music.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

import static cn.ncw.blue_archive_music.base.CommonVariable.BlueArchiveMusicIds;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(@NotNull Consumer<FinishedRecipe> consumer) {

        addBlockRecipe(consumer);
        addItemRecipe(consumer);
        addToolRecipe(consumer);

    }

    private void addBlockRecipe(@NotNull Consumer<FinishedRecipe> consumer) {

    }

    private void addItemRecipe(@NotNull Consumer<FinishedRecipe> consumer) {


        for (int i = 0; i < BlueArchiveMusicIds.size(); i++) {
            int var1;
            if (i == BlueArchiveMusicIds.size() - 1) {
                var1 = 0;
            } else {
                var1 = i + 1;
            }
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.BlueArchiveMusicDiscItems.get(BlueArchiveMusicIds.get(var1)).get())
                    .requires(ModItems.BlueArchiveMusicDiscItems.get(BlueArchiveMusicIds.get(i)).get())
                    .unlockedBy("has_" + BlueArchiveMusicIds.get(i), has(ModItems.BlueArchiveMusicDiscItems.get(BlueArchiveMusicIds.get(i)).get()))
                    .save(consumer, recipeId(BlueArchiveMusicIds.get(i) + "_to_" + BlueArchiveMusicIds.get(var1)));
        }

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.BlueArchiveMusicDiscItems.get(BlueArchiveMusicIds.get(0)).get())
                .pattern("ABA")
                .pattern("BCB")
                .pattern("ABA")
                .define('A', Items.BLUE_DYE)
                .define('B', Items.PURPLE_DYE)
                .define('C', Items.AMETHYST_SHARD)
                .unlockedBy("has_amethyst_shard", has(Items.AMETHYST_SHARD))
                .save(consumer, recipeId("theme_01_recipe"));

    }

    private void addToolRecipe(@NotNull Consumer<FinishedRecipe> consumer) {


    }

    // 生成资源位置
    private ResourceLocation recipeId(String name) {
        return ResourceLocation.fromNamespaceAndPath(BAMusic.MOD_ID, name);
    }

}
