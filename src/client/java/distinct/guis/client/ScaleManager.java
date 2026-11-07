package distinct.guis.client;

import com.mojang.blaze3d.platform.Window;
import distinct.guis.client.config.DistinctConfig;
import distinct.guis.client.config.GuiTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;

/** The maths behind per-element GUI scale. */
public final class ScaleManager {
	/** GUI scale forced on the window while the current screen is open. 0 = vanilla. */
	private static int screenOverride = 0;
	private static boolean bypass = false;

	private ScaleManager() {}

	/** Used by WindowMixin. */
	public static int screenOverride() {
		return bypass ? 0 : screenOverride;
	}

	public static int maxScale(int framebufferWidth, int framebufferHeight) {
		return Math.max(1, Math.min(framebufferWidth / 320, framebufferHeight / 240));
	}

	/** The GUI scale vanilla would use right now (from the Options menu), ignoring this mod. */
	public static int vanillaScale(Minecraft mc) {
		Window w = mc.getWindow();
		bypass = true;
		try {
			return w.calculateScale(mc.options.guiScale().get(), mc.options.forceUnicodeFont().get());
		} finally {
			bypass = false;
		}
	}

	public static int maxScale(Minecraft mc) {
		Window w = mc.getWindow();
		return maxScale(w.getWidth(), w.getHeight());
	}

	public static GuiTarget screenTarget(Screen screen) {
		if (screen instanceof ChatScreen) return GuiTarget.SCREEN_CHAT;
		if (screen instanceof InventoryScreen || screen instanceof CreativeModeInventoryScreen) return GuiTarget.SCREEN_INVENTORY;
		if (screen instanceof AbstractContainerScreen<?>) return GuiTarget.SCREEN_CONTAINERS;
		if (screen instanceof PauseScreen) return GuiTarget.SCREEN_PAUSE;
		if (screen instanceof TitleScreen) return GuiTarget.SCREEN_TITLE;
		if (screen instanceof OptionsScreen || screen instanceof OptionsSubScreen) return GuiTarget.SCREEN_OPTIONS;
		if (screen instanceof SelectWorldScreen || screen instanceof JoinMultiplayerScreen) return GuiTarget.SCREEN_WORLDS;
		if (screen instanceof DeathScreen) return GuiTarget.SCREEN_DEATH;
		return GuiTarget.SCREEN_OTHER;
	}

	/** Called right before Minecraft.setScreen() builds the new screen. */
	public static void onScreenChange(Minecraft mc, Screen next) {
		Window window = mc.getWindow();
		if (window == null) {
			return;
		}
		screenOverride = next == null ? 0 : DistinctConfig.get(screenTarget(next));
		int scale = vanillaOrOverride(mc, window);
		if (scale != (int) window.getGuiScale()) {
			window.setGuiScale(scale);
		}
	}

	/** Re-applies the scale to the screen that is open right now (live preview in the config screen). */
	public static void refreshCurrentScreen(Minecraft mc) {
		Screen s = mc.screen;
		screenOverride = s == null ? 0 : DistinctConfig.get(screenTarget(s));
		mc.resizeDisplay();
	}

	private static int vanillaOrOverride(Minecraft mc, Window window) {
		return window.calculateScale(mc.options.guiScale().get(), mc.options.forceUnicodeFont().get());
	}

	/** Factor to multiply a HUD element by so it ends up at its own GUI scale. */
	public static float hudFactor(Minecraft mc, GuiTarget target) {
		int wanted = DistinctConfig.get(target);
		if (wanted <= 0) {
			wanted = vanillaScale(mc);
		}
		wanted = Math.min(wanted, Math.max(maxScale(mc), vanillaScale(mc)));
		double current = mc.getWindow().getGuiScale();
		return current <= 0 ? 1f : (float) (wanted / current);
	}
}
