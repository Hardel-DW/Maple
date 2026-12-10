package fr.hardel.maple.optimisation.section;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.chunk.PalettedContainerFactory;

public final class SharedSectionData {
    private final Map<Object, PalettedContainer.Data<?>> singleValues = new ConcurrentHashMap<>();
    private final DiscardingSection imposterSection;

    public SharedSectionData(PalettedContainerFactory factory) {
        this.imposterSection = new DiscardingSection(factory);
    }

    public DiscardingSection imposterSection() {
        return this.imposterSection;
    }

    public void shareStates(LevelChunkSection[] sections) {
        for (LevelChunkSection section : sections) {
            ((SingleValueSharing) section.getStates()).maple$share(this);
        }
    }

    public void share(LevelChunkSection[] sections) {
        for (LevelChunkSection section : sections) {
            ((SingleValueSharing) section.getStates()).maple$share(this);
            ((SingleValueSharing) section.getBiomes()).maple$share(this);
        }
    }

    @SuppressWarnings("unchecked")
    public <T> PalettedContainer.Data<T> canonical(T value, PalettedContainer.Data<T> data) {
        return (PalettedContainer.Data<T>) this.singleValues.computeIfAbsent(value, key -> data);
    }
}
