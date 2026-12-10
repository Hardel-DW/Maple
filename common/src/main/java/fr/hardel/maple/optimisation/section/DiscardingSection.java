package fr.hardel.maple.optimisation.section;

import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainerFactory;

public final class DiscardingSection extends LevelChunkSection {
    DiscardingSection(PalettedContainerFactory factory) {
        super(factory);
    }

    @Override
    public BlockState setBlockState(int sectionX, int sectionY, int sectionZ, BlockState state, boolean checkThreading) {
        return Blocks.AIR.defaultBlockState();
    }

    @Override
    public void fillBiome(BiomeResolver biomeResolver, int minX, int minY, int minZ) {
    }
}
