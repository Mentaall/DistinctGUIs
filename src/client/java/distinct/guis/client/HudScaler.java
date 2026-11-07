package distinct.guis.client;

import distinct.guis.DistinctGUIs;
import distinct.guis.client.config.GuiTarget;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;

/** Wraps every vanilla HUD element so it can be drawn at its own GUI scale. */
public final class HudScaler {
	private HudScaler() {}

	public static void register() {
		for (GuiTarget target : GuiTarget.values()) {
			if (target.hudElementPath == null) {
				continue;
			}
			Identifier id = Identifier.withDefaultNamespace(target.hudElementPath);
			try {
				HudElementRegistry.replaceElement(id, original -> wrap(target, original));
			} catch (RuntimeException e) {
				DistinctGUIs.LOGGER.warn("HUD element '{}' not found, {} can't be scaled: {}",
						id, target.label, e.getMessage());
			}
		}
	}

	private static HudElement wrap(GuiTarget target, HudElement original) {
		return (graphics, deltaTracker) -> {
			float f = ScaleManager.hudFactor(Minecraft.getInstance(), target);
			if (Math.abs(f - 1f) < 0.0001f) {
				original.render(graphics, deltaTracker);
				return;
			}
			float ax = graphics.guiWidth() * target.anchorX + target.offsetX;
			float ay = graphics.guiHeight() * target.anchorY + target.offsetY;
			var pose = graphics.pose();
			pose.pushMatrix();
			pose.translate(ax, ay);
			pose.scale(f, f);
			pose.translate(-ax, -ay);
			try {
				original.render(graphics, deltaTracker);
			} finally {
				pose.popMatrix();
			}
		};
	}
}
