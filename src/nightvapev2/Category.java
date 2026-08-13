package net.minecraft.client.nightvapev2;

/**
 * Night Vape V2 - Module Categories
 * Mirrors the Vape V4 category layout with icon assets.
 */
public enum Category {

    COMBAT("Combat", "blatanticon"),
    MOVEMENT("Movement", "worldicon"),
    RENDER("Render", "rendericon"),
    PLAYER("Player", "inventoryicon"),
    UTILS("Utility", "utilityicon"),
    TARGETS("Targets", "targetinfoicon"),
    EXPLOITS("Exploits", "warning.png"),
    GUI("GUI", "guisettings"),
    HIDDEN("Hidden", null);

    private final String displayName;
    private final String iconName;

    Category(String displayName, String iconName) {
        this.displayName = displayName;
        this.iconName = iconName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Returns the asset filename (without .png) for this category's icon,
     * or null if no icon should be displayed.
     */
    public String getIconName() {
        return iconName;
    }
}