package net.minecraft.client.nightvapev2;

/**
 * Night Vape V2 - Base Module Class
 *
 * All modules extend this class. Provides toggle state, keybind,
 * category, and basic info used by the ClickGUI and ModuleManager.
 *
 * V2 design: clean base class with no legacy dependencies.
 * Settings use simple float/int/string/boolean fields with annotations
 * for the GUI to discover and render automatically.
 */
public abstract class Module {

    private final String name;
    private final String description;
    private final Category category;
    private int keybind;
    private boolean enabled;
    private boolean hidden;

    public Module(String name, String description, Category category, int defaultKey) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.keybind = defaultKey;
        this.enabled = false;
        this.hidden = false;
    }

    // ---- Toggle ----

    public final void toggle() {
        if (enabled) {
            onDisable();
        } else {
            onEnable();
        }
        enabled = !enabled;
    }

    public final boolean isEnabled() {
        return enabled;
    }

    public final void setEnabled(boolean state) {
        if (state && !enabled) {
            onEnable();
            enabled = true;
        } else if (!state && enabled) {
            onDisable();
            enabled = false;
        }
    }

    // ---- Lifecycle callbacks (override in subclasses) ----

    protected void onEnable() {
    }

    protected void onDisable() {
    }

    // ---- Accessors ----

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public int getKeybind() {
        return keybind;
    }

    public void setKeybind(int key) {
        this.keybind = key;
    }

    public boolean isHidden() {
        return hidden;
    }

    public void setHidden(boolean hidden) {
        this.hidden = hidden;
    }

    /**
     * Returns the key name for display in the GUI bind field.
     * Uses LWJGL key code to name mapping.
     */
    public String getKeyName() {
        return net.lax1dude.eaglercraft.v1_8.Keyboard.getKeyName(keybind);
    }
}