package dev.aaronhowser.mods.aaron.mixin;

import dev.aaronhowser.mods.aaron.registry.actual.AaronAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

	@ModifyConstant(
		method = "travel",
		constant = @Constant(floatValue = 0.91F),
		require = 2
	)
	private float aaron$modifyHorizontalAirDrag(float originalDrag) {
		LivingEntity livingEntity = (LivingEntity) (Object) this;
		if (livingEntity.onGround()) return originalDrag;

		AttributeInstance airDragAttribute = livingEntity.getAttribute(AaronAttributes.HORIZONTAL_AIR_DRAG);
		if (airDragAttribute == null) return originalDrag;

		return (float) airDragAttribute.getValue();
	}
}