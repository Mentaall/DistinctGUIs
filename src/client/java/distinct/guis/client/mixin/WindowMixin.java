package distinct.guis.client.mixin;

import com.mojang.blaze3d.platform.Window;
import distinct.guis.client.ScaleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Window.class)
public class WindowMixin {
	/** While a screen with its own GUI scale is open, replace the scale vanilla calculates. */
	@Inject(method = "calculateScale", at = @At("RETURN"), cancellable = true)
	private void distinctguis$overrideScale(int guiScale, boolean forceUnicode, CallbackInfoReturnable<Integer> cir) {
		int override = ScaleManager.screenOverride();
		if (override > 0) {
			Window self = (Window) (Object) this;
			cir.setReturnValue(Math.min(override, ScaleManager.maxScale(self.getWidth(), self.getHeight())));
		}
	}
}
