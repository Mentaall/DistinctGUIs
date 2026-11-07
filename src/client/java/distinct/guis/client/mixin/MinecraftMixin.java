package distinct.guis.client.mixin;

import distinct.guis.client.ScaleManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
	/** Pick the screen's GUI scale before the screen lays itself out. */
	@Inject(method = "setScreen", at = @At("HEAD"))
	private void distinctguis$beforeSetScreen(Screen screen, CallbackInfo ci) {
		ScaleManager.onScreenChange((Minecraft) (Object) this, screen);
	}
}
