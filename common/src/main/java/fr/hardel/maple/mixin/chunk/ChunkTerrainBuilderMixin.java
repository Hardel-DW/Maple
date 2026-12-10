package fr.hardel.maple.mixin.chunk;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import fr.hardel.maple.optimisation.surface.RuleCompiler;
import fr.hardel.maple.optimisation.surface.SurfaceRules;
import net.minecraft.world.level.levelgen.ChunkTerrainBuilder;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.material.MaterialRuleContext;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.RuleEvaluator;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkTerrainBuilder.class)
public abstract class ChunkTerrainBuilderMixin {
    @Shadow
    @Final
    private RuleEvaluator ruleEvaluator;

    @WrapOperation(
        method = "<init>",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/levelgen/material/rule/MaterialRule;compile(Lnet/minecraft/world/level/levelgen/material/MaterialRuleContext;)"
                + "Lnet/minecraft/world/level/levelgen/material/rule/RuleEvaluator;"
        )
    )
    private RuleEvaluator maple$compileWithBounds(MaterialRule rule, MaterialRuleContext context, Operation<RuleEvaluator> original, @Local(argsOnly = true) RandomState randomState) {
        return new RuleCompiler(context, randomState).compile(rule);
    }

    @Inject(method = "fillColumn", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/material/MaterialRuleContext;updateXZ(IIII)V", shift = At.Shift.AFTER))
    private void maple$resolveColumnGuards(CallbackInfo callback) {
        ((SurfaceRules) this.ruleEvaluator).moveToColumn();
    }
}
