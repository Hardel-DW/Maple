package fr.hardel.maple.mixin.chunk;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Biome.class)
public abstract class BiomeMixin {
    @Shadow
    private float getHeightAdjustedTemperature(BlockPos pos, int seaLevel) {
        throw new AssertionError();
    }

    @WrapMethod(method = "getTemperature")
    private float maple$computeWithoutTheCache(BlockPos pos, int seaLevel, Operation<Float> original) {
        return this.getHeightAdjustedTemperature(pos, seaLevel);
    }
}
