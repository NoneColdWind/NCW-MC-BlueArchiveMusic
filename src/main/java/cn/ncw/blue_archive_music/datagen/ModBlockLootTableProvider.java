package cn.ncw.blue_archive_music.datagen;

import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class ModBlockLootTableProvider extends BlockLootSubProvider {

    // 需要生成的方块列表
    private final List<Supplier<Block>> blocks = List.of(
    );

    protected ModBlockLootTableProvider() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        // 为每个方块设置掉落物

    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return blocks.stream().map(Supplier::get).toList();
    }
}
