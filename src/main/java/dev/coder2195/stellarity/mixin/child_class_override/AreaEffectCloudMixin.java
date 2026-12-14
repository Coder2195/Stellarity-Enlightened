package dev.coder2195.stellarity.mixin.child_class_override;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.coder2195.stellarity.entity.SizedMovingAreaEffectCloud;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(AreaEffectCloud.class)
public abstract class AreaEffectCloudMixin extends Entity {
	public AreaEffectCloudMixin(EntityType<?> type, Level level) {
		super(type, level);
	}

	@Definition(id = "tickCount", field = "Lnet/minecraft/world/entity/AreaEffectCloud;tickCount:I")
	@Expression("this.tickCount % 5 == 0")
	@ModifyExpressionValue(method = "serverTick", at = @At("MIXINEXTRAS:EXPRESSION"))
	private boolean sizedMovingAreaEffectCloudDelay(boolean original) {
		return (Entity) this instanceof SizedMovingAreaEffectCloud || original;
	}
}
