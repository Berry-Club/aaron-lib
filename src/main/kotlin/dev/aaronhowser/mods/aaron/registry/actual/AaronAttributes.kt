package dev.aaronhowser.mods.aaron.registry.actual

import dev.aaronhowser.mods.aaron.AaronLib
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.entity.ai.attributes.Attribute
import net.minecraft.world.entity.ai.attributes.RangedAttribute
import net.neoforged.neoforge.registries.DeferredHolder
import net.neoforged.neoforge.registries.DeferredRegister
import java.util.function.Supplier

object AaronAttributes {

	val ATTRIBUTE_REGISTRY: DeferredRegister<Attribute> =
		DeferredRegister.create(BuiltInRegistries.ATTRIBUTE, AaronLib.MOD_ID)

	@JvmField
	val HORIZONTAL_AIR_DRAG: DeferredHolder<Attribute, RangedAttribute> =
		ATTRIBUTE_REGISTRY.register(
			"horizontal_air_drag",
			Supplier {
				val attribute = RangedAttribute(
					"attribute.name.aaron.horizontal_air_drag",
					0.91,
					0.0,
					1.0
				)

				attribute.setSyncable(true)
				attribute
			}
		)
}