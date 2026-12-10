package fr.hardel.maple.optimisation.surface;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.material.rule.RuleEvaluator;
import org.jspecify.annotations.Nullable;

public final class SurfaceRules implements RuleEvaluator {
    private final RuleEvaluator root;
    private final Guard[] columnGuards;

    SurfaceRules(RuleEvaluator root, Guard[] columnGuards) {
        this.root = root;
        this.columnGuards = columnGuards;
    }

    public void moveToColumn() {
        for (Guard guard : this.columnGuards) {
            guard.resolve();
        }
    }

    @Override
    public @Nullable BlockState tryApply(int blockX, int blockY, int blockZ) {
        return this.root.tryApply(blockX, blockY, blockZ);
    }
}
