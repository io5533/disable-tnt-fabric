package io5533.disabletnt.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ServerExplosion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(ServerExplosion.class)
public class DisableExplosionMixin {
	@Inject(at = @At("HEAD"), method = "explode", cancellable = true)
	private void explode(CallbackInfoReturnable<Integer> cir) {
		cir.setReturnValue(0);
	}

	@Inject(method = "calculateExplodedPositions()Ljava/util/List;", at = @At("HEAD"), cancellable = true)
	private void disableBlockBlow(CallbackInfoReturnable<List<BlockPos>> cir) {
		cir.setReturnValue(new ArrayList<>());
	}
}