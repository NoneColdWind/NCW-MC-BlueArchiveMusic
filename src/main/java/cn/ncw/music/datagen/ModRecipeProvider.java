package cn.ncw.music.datagen;
import java.util.concurrent.CompletableFuture;

import cn.ncw.music.NCWMusic;
import cn.ncw.music.base.CommonVariable;
import cn.ncw.music.item.NCWModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.NonNull;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registryLookup, @NonNull RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);
                shaped(RecipeCategory.MISC, NCWModItems.MUSIC_DISC_ITEMS.get(CommonVariable.BlueArchiveMusicIds.getFirst()))
                        .pattern("ABA")
                        .pattern("BCB")
                        .pattern("ABA")
                        .define('A', Items.BLUE_DYE)
                        .define('B', Items.LIGHT_BLUE_DYE)
                        .define('C', Items.AMETHYST_SHARD)
                        .unlockedBy(getHasName(NCWModItems.MUSIC_DISC_ITEMS.get(CommonVariable.BlueArchiveMusicIds.getFirst())), has(Items.CRAFTING_TABLE))
                        .save(output);

                for (int i = 1; i < CommonVariable.BlueArchiveMusicIds.size(); i++) {
                    shapeless(RecipeCategory.MISC, NCWModItems.MUSIC_DISC_ITEMS.get(CommonVariable.BlueArchiveMusicIds.get(i)))
                            .requires(NCWModItems.MUSIC_DISC_ITEMS.get(CommonVariable.BlueArchiveMusicIds.get(i - 1)))
                            .unlockedBy(getHasName(NCWModItems.MUSIC_DISC_ITEMS.get(CommonVariable.BlueArchiveMusicIds.get(i))), has(NCWModItems.MUSIC_DISC_ITEMS.get(CommonVariable.BlueArchiveMusicIds.get(i - 1))))
                            .save(output);
                }

            }
        };
    }

    @Override
    public @NonNull String getName() {
        return "ModRecipeProvider";
    }
}
