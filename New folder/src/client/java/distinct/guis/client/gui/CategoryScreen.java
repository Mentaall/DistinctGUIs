package distinct.guis.client.gui;

import distinct.guis.client.ScaleManager;
import distinct.guis.client.config.DistinctConfig;
import distinct.guis.client.config.GuiTarget;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.Arrays;
import java.util.List;

/** One vanilla-style button per target. Click to cycle: Default, 1, 2, 3 ... max. */
public class CategoryScreen extends Screen {
	private final Screen parent;
	private final GuiTarget.Category category;

	public CategoryScreen(Screen parent, GuiTarget.Category category) {
		super(Component.literal(category.label));
		this.parent = parent;
		this.category = category;
	}

	@Override
	protected void init() {
		List<GuiTarget> targets = Arrays.stream(GuiTarget.values())
				.filter(t -> t.category == category).toList();
		int colW = 150, gap = 10;
		int left = this.width / 2 - colW - gap / 2;
		int perCol = (targets.size() + 1) / 2;
		for (int i = 0; i < targets.size(); i++) {
			GuiTarget t = targets.get(i);
			int col = i / perCol, row = i % perCol;
			int x = left + col * (colW + gap);
			int y = 40 + row * 24;
			addRenderableWidget(Button.builder(label(t), b -> {
				cycle(t);
				b.setMessage(label(t));
				if (category == GuiTarget.Category.SCREENS) {
					// live preview: re-lays out whatever screen is open (this one included)
					ScaleManager.refreshCurrentScreen(this.minecraft);
				}
			}).bounds(x, y, colW, 20).build());
		}
		addRenderableWidget(Button.builder(Component.translatable("gui.done"), b -> onClose())
				.bounds(this.width / 2 - 100, this.height - 27, 200, 20).build());
	}

	private static Component label(GuiTarget t) {
		int v = DistinctConfig.get(t);
		return Component.literal(t.label + ": " + (v == 0 ? "Default" : "GUI " + v));
	}

	private void cycle(GuiTarget t) {
		int max = Math.max(ScaleManager.maxScale(this.minecraft), 4);
		int next = DistinctConfig.get(t) + 1;
		DistinctConfig.set(t, next > max ? 0 : next);
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
		super.render(graphics, mouseX, mouseY, partialTick);
		graphics.drawCenteredString(this.font, this.title, this.width / 2, 15, 0xFFFFFFFF);
	}

	@Override
	public void onClose() {
		DistinctConfig.save();
		this.minecraft.setScreen(this.parent);
	}
}
