package com.cangaco.mixin;

import com.cangaco.Cangaco;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NoiseGeneratorSettings.class)
public abstract class NoiseGeneratorSettingsMixin {
	@Inject(method = "seaLevel", at = @At("RETURN"), cancellable = true)
	private void cangaco$lowerSeaLevel(CallbackInfoReturnable<Integer> cir) {
		if (cir.getReturnValue() == 63) {
			cir.setReturnValue(Cangaco.SEA_LEVEL);
		}
	}
}
