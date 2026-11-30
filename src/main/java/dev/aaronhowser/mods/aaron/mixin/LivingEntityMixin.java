package dev.aaronhowser.mods.aaron.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import dev.aaronhowser.mods.aaron.registry.actual.AaronAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

	@Inject(
		method = "travel",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/entity/LivingEntity;handleRelativeFrictionAndCalculateMovement(Lnet/minecraft/world/phys/Vec3;F)Lnet/minecraft/world/phys/Vec3;"
		)
	)
	private void aaron$modifyHorizontalAirDrag(
		CallbackInfo callbackInfo,
		@Local(ordinal = 1) LocalFloatRef horizontalDrag
	) {
		LivingEntity livingEntity = (LivingEntity) (Object) this;
		if (livingEntity.onGround()) return;

		AttributeInstance airDragAttribute = livingEntity.getAttribute(AaronAttributes.HORIZONTAL_AIR_DRAG);
		if (airDragAttribute == null) return;

		double airDrag = airDragAttribute.getValue();
		double defaultAirDrag = airDragAttribute
			.getAttribute()
			.value()
			.getDefaultValue();

		if (airDrag == defaultAirDrag) return;

		horizontalDrag.set((float) airDrag);
	}
}