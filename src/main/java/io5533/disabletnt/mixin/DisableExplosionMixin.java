package io5533.disabletnt.mixin;

import net.minecraft.server.level.ServerLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLevel.class)
public class DisableExplosionMixin {
	@Inject(at = @At("HEAD"), method = "explode", cancellable = true)
	private void explode(CallbackInfo ci) {
		ci.cancel();
	}
}