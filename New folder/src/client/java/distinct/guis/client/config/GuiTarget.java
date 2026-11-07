package distinct.guis.client.config;

/**
 * Every thing that can get its own GUI scale.
 *
 * HUD targets point at a Fabric API HUD element id and say which point of the screen the
 * element is scaled around (so it grows/shrinks in place instead of drifting to a corner).
 * Screen targets are applied by changing the real window GUI scale while that screen is open.
 */
public enum GuiTarget {
	// ---- HUD: bars & items ----
	CROSSHAIR(Category.HUD_ELEMENTS, "Crosshair", "crosshair", 0.5f, 0.5f, 0, 0),
	HOTBAR(Category.HUD_ELEMENTS, "Hotbar", "hotbar", 0.5f, 1f, 0, 0),
	HEALTH(Category.HUD_ELEMENTS, "Health", "health_bar", 0.5f, 1f, -91, -30),
	ARMOR(Category.HUD_ELEMENTS, "Armor", "armor_bar", 0.5f, 1f, -91, -40),
	FOOD(Category.HUD_ELEMENTS, "Hunger", "food_bar", 0.5f, 1f, 91, -30),
	AIR(Category.HUD_ELEMENTS, "Air Bubbles", "air_bar", 0.5f, 1f, 91, -40),
	MOUNT_HEALTH(Category.HUD_ELEMENTS, "Mount Health", "mount_health", 0.5f, 1f, 91, -30),
	XP_BAR(Category.HUD_ELEMENTS, "Experience Bar", "info_bar", 0.5f, 1f, 0, -24),
	XP_LEVEL(Category.HUD_ELEMENTS, "Experience Level", "experience_level", 0.5f, 1f, 0, -31),
	HELD_ITEM_NAME(Category.HUD_ELEMENTS, "Held Item Name", "held_item_tooltip", 0.5f, 1f, 0, -50),
	STATUS_EFFECTS(Category.HUD_ELEMENTS, "Status Effects", "status_effects", 1f, 0f, 0, 0),
	SPECTATOR_MENU(Category.HUD_ELEMENTS, "Spectator Menu", "spectator_menu", 0.5f, 1f, 0, 0),

	// ---- HUD: overlays & text ----
	BOSS_BAR(Category.HUD_OVERLAYS, "Boss Bars", "boss_bar", 0.5f, 0f, 0, 0),
	CHAT(Category.HUD_OVERLAYS, "Chat", "chat", 0f, 1f, 0, -40),
	SCOREBOARD(Category.HUD_OVERLAYS, "Scoreboard", "scoreboard_sidebar", 1f, 0.5f, 0, 0),
	TAB_LIST(Category.HUD_OVERLAYS, "Player List (Tab)", "tab_list", 0.5f, 0f, 0, 10),
	TITLE(Category.HUD_OVERLAYS, "Title & Subtitle", "title_and_subtitle", 0.5f, 0.5f, 0, 0),
	ACTION_BAR(Category.HUD_OVERLAYS, "Action Bar", "overlay_message", 0.5f, 1f, 0, -68),
	SUBTITLES(Category.HUD_OVERLAYS, "Caption Subtitles", "subtitles", 1f, 1f, 0, 0),

	// ---- Screens ----
	SCREEN_INVENTORY(Category.SCREENS, "Inventory", null, 0, 0, 0, 0),
	SCREEN_CONTAINERS(Category.SCREENS, "Chests & Containers", null, 0, 0, 0, 0),
	SCREEN_PAUSE(Category.SCREENS, "Pause Menu", null, 0, 0, 0, 0),
	SCREEN_TITLE(Category.SCREENS, "Title Screen", null, 0, 0, 0, 0),
	SCREEN_OPTIONS(Category.SCREENS, "Options Menus", null, 0, 0, 0, 0),
	SCREEN_WORLDS(Category.SCREENS, "Worlds & Servers", null, 0, 0, 0, 0),
	SCREEN_CHAT(Category.SCREENS, "Chat Screen", null, 0, 0, 0, 0),
	SCREEN_DEATH(Category.SCREENS, "Death Screen", null, 0, 0, 0, 0),
	SCREEN_OTHER(Category.SCREENS, "All Other Screens", null, 0, 0, 0, 0);

	public enum Category {
		HUD_ELEMENTS("HUD: Bars & Items"),
		HUD_OVERLAYS("HUD: Overlays & Text"),
		SCREENS("Menus & Screens");

		public final String label;

		Category(String label) {
			this.label = label;
		}
	}

	public final Category category;
	public final String label;
	/** Path of the vanilla HUD element id (namespace minecraft), or null for screens. */
	public final String hudElementPath;
	public final float anchorX, anchorY; // fraction of screen size
	public final int offsetX, offsetY;   // extra pixels (in GUI units)

	GuiTarget(Category category, String label, String hudElementPath,
			float anchorX, float anchorY, int offsetX, int offsetY) {
		this.category = category;
		this.label = label;
		this.hudElementPath = hudElementPath;
		this.anchorX = anchorX;
		this.anchorY = anchorY;
		this.offsetX = offsetX;
		this.offsetY = offsetY;
	}

	public String key() {
		return name().toLowerCase();
	}
}
