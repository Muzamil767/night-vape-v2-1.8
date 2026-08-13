package net.minecraft.client.nightvapev2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Night Vape V2 - Module Manager
 *
 * Central registry for all modules. Handles registration, lookup,
 * toggling by keybind, and category queries for the ClickGUI.
 */
public class ModuleManager {

    private static final ModuleManager INSTANCE = new ModuleManager();
    private final List<Module> modules = new ArrayList<>();

    private ModuleManager() {
    }

    public static ModuleManager getInstance() {
        return INSTANCE;
    }

    /**
     * Registers a module and sorts the list by category then name.
     */
    public void register(Module module) {
        modules.add(module);
        modules.sort(Comparator.comparing((Module m) -> m.getCategory().ordinal())
                .thenComparing(Module::getName));
    }

    /**
     * Returns an unmodifiable view of all registered modules.
     */
    public List<Module> getModules() {
        return Collections.unmodifiableList(modules);
    }

    /**
     * Returns modules in the given category, excluding hidden ones.
     */
    public List<Module> getModules(Category category) {
        List<Module> result = new ArrayList<>();
        for (Module m : modules) {
            if (m.getCategory() == category && !m.isHidden()) {
                result.add(m);
            }
        }
        return result;
    }

    /**
     * Returns all categories that have at least one visible module registered.
     */
    public List<Category> getActiveCategories() {
        List<Category> cats = new ArrayList<>();
        for (Category cat : Category.values()) {
            if (cat == Category.HIDDEN) continue;
            for (Module m : modules) {
                if (m.getCategory() == cat && !m.isHidden()) {
                    cats.add(cat);
                    break;
                }
            }
        }
        return cats;
    }

    /**
     * Finds a module by name (case-insensitive).
     */
    public Module getModule(String name) {
        for (Module m : modules) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    /**
     * Called from the keybind handler in Minecraft.java.
     * Toggles the module bound to the pressed key.
     */
    public void onKeyPressed(int keyCode) {
        for (Module m : modules) {
            if (m.getKeybind() == keyCode) {
                m.toggle();
                return;
            }
        }
    }
}