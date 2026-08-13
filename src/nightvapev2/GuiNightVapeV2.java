package net.minecraft.client.nightvapev2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import net.lax1dude.eaglercraft.v1_8.Keyboard;
import net.lax1dude.eaglercraft.v1_8.opengl.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;

/**
 * Night Vape V2 - ClickGUI
 *
 * Vape V4-inspired ClickGUI built with the downloaded PNG assets.
 * Layout: dark translucent background, category sidebar on the left
 * with icon tabs, module list panel on the right with toggle switches,
 * bind button, and expand arrows.
 *
 * Opens with RSHIFT (default). ESC or the close button exits.
 *
 * Asset path: assets/nightvapev2/gui/
 */
public class GuiNightVapeV2 extends GuiScreen {

    // ---- Asset resource locations ----
    private static final String ASSET_BASE = "nightvapev2:gui/";

    public static final ResourceLocation TEX_GUI_V4      = new ResourceLocation(ASSET_BASE + "guiv4.png");
    public static final ResourceLocation TEX_GUI_VAPE    = new ResourceLocation(ASSET_BASE + "guivape.png");
    public static final ResourceLocation TEX_TEXT_V4     = new ResourceLocation(ASSET_BASE + "textv4.png");
    public static final ResourceLocation TEX_TEXT_VAPE   = new ResourceLocation(ASSET_BASE + "textvape.png");
    public static final ResourceLocation TEX_VAPE_LOGO   = new ResourceLocation(ASSET_BASE + "vape.png");
    public static final ResourceLocation TEX_CLOSE       = new ResourceLocation(ASSET_BASE + "close.png");
    public static final ResourceLocation TEX_CLOSE_MINI  = new ResourceLocation(ASSET_BASE + "closemini.png");
    public static final ResourceLocation TEX_BACK        = new ResourceLocation(ASSET_BASE + "back.png");
    public static final ResourceLocation TEX_ADD         = new ResourceLocation(ASSET_BASE + "add.png");
    public static final ResourceLocation TEX_EDIT        = new ResourceLocation(ASSET_BASE + "edit.png");
    public static final ResourceLocation TEX_PIN         = new ResourceLocation(ASSET_BASE + "pin.png");
    public static final ResourceLocation TEX_SEARCH      = new ResourceLocation(ASSET_BASE + "search.png");
    public static final ResourceLocation TEX_DOTS        = new ResourceLocation(ASSET_BASE + "dots.png");
    public static final ResourceLocation TEX_ALERT       = new ResourceLocation(ASSET_BASE + "alert.png");
    public static final ResourceLocation TEX_INFO        = new ResourceLocation(ASSET_BASE + "info.png");
    public static final ResourceLocation TEX_DISCORD     = new ResourceLocation(ASSET_BASE + "discord.png");
    public static final ResourceLocation TEX_WARNING     = new ResourceLocation(ASSET_BASE + "warning.png");

    // Category tab assets
    public static final ResourceLocation TEX_LEGIT_TAB       = new ResourceLocation(ASSET_BASE + "legittab.png");
    public static final ResourceLocation TEX_BLATANT_ICON    = new ResourceLocation(ASSET_BASE + "blatanticon.png");
    public static final ResourceLocation TEX_RENDER_ICON     = new ResourceLocation(ASSET_BASE + "rendericon.png");
    public static final ResourceLocation TEX_WORLD_ICON      = new ResourceLocation(ASSET_BASE + "worldicon.png");
    public static final ResourceLocation TEX_INVENTORY_ICON  = new ResourceLocation(ASSET_BASE + "inventoryicon.png");
    public static final ResourceLocation TEX_UTILITY_ICON    = new ResourceLocation(ASSET_BASE + "utilityicon.png");
    public static final ResourceLocation TEX_TARGET_INFO     = new ResourceLocation(ASSET_BASE + "targetinfoicon.png");
    public static final ResourceLocation TEX_OVERLAYS_ICON   = new ResourceLocation(ASSET_BASE + "overlaysicon.png");
    public static final ResourceLocation TEX_RADAR_ICON      = new ResourceLocation(ASSET_BASE + "radaricon.png");
    public static final ResourceLocation TEX_TEXT_GUI_ICON   = new ResourceLocation(ASSET_BASE + "textguiicon.png");
    public static final ResourceLocation TEX_PROFILES_ICON   = new ResourceLocation(ASSET_BASE + "profilesicon.png");
    public static final ResourceLocation TEX_COMBO_ICON      = new ResourceLocation(ASSET_BASE + "combaticon.png");
    public static final ResourceLocation TEX_MINI_ICON       = new ResourceLocation(ASSET_BASE + "miniicon.png");
    public static final ResourceLocation TEX_FRIENDS_TAB     = new ResourceLocation(ASSET_BASE + "friendstab.png");
    public static final ResourceLocation TEX_TARGETS_TAB     = new ResourceLocation(ASSET_BASE + "targetstab.png");
    public static final ResourceLocation TEX_RENDER_TAB      = new ResourceLocation(ASSET_BASE + "rendertab.png");
    public static final ResourceLocation TEX_OVERLAYS_TAB    = new ResourceLocation(ASSET_BASE + "overlaystab.png");
    public static final ResourceLocation TEX_BLOCKED_TAB     = new ResourceLocation(ASSET_BASE + "blockedtab.png");
    public static final ResourceLocation TEX_ALLOWED_TAB     = new ResourceLocation(ASSET_BASE + "allowedtab.png");

    // Module list assets
    public static final ResourceLocation TEX_ARROW_MODULE    = new ResourceLocation(ASSET_BASE + "arrowmodule.png");
    public static final ResourceLocation TEX_EXPAND_RIGHT    = new ResourceLocation(ASSET_BASE + "expandright.png");
    public static final ResourceLocation TEX_EXPAND_UP       = new ResourceLocation(ASSET_BASE + "expandup.png");
    public static final ResourceLocation TEX_EXPAND_ICON     = new ResourceLocation(ASSET_BASE + "expandicon.png");

    // Settings / controls
    public static final ResourceLocation TEX_GUI_SLIDER      = new ResourceLocation(ASSET_BASE + "guislider.png");
    public static final ResourceLocation TEX_GUI_SLIDER_RAIN = new ResourceLocation(ASSET_BASE + "guisliderrain.png");
    public static final ResourceLocation TEX_RANGE           = new ResourceLocation(ASSET_BASE + "range.png");
    public static final ResourceLocation TEX_RANGE_ARROW     = new ResourceLocation(ASSET_BASE + "rangearrow.png");
    public static final ResourceLocation TEX_BIND            = new ResourceLocation(ASSET_BASE + "bind.png");
    public static final ResourceLocation TEX_BIND_BKG        = new ResourceLocation(ASSET_BASE + "bindbkg.png");
    public static final ResourceLocation TEX_COLOR_PREVIEW   = new ResourceLocation(ASSET_BASE + "colorpreview.png");
    public static final ResourceLocation TEX_GUI_SETTINGS    = new ResourceLocation(ASSET_BASE + "guisettings.png");
    public static final ResourceLocation TEX_CUSTOM_SETTINGS = new ResourceLocation(ASSET_BASE + "customsettings.png");
    public static final ResourceLocation TEX_ALLOWED_ICON    = new ResourceLocation(ASSET_BASE + "allowedicon.png");
    public static final ResourceLocation TEX_BLOCKED_ICON    = new ResourceLocation(ASSET_BASE + "blockedicon.png");

    // Overlay / HUD
    public static final ResourceLocation TEX_BLUR            = new ResourceLocation(ASSET_BASE + "blur.png");
    public static final ResourceLocation TEX_BLUR_NOTIF      = new ResourceLocation(ASSET_BASE + "blurnotif.png");
    public static final ResourceLocation TEX_NOTIFICATION     = new ResourceLocation(ASSET_BASE + "notification.png");
    public static final ResourceLocation TEX_TARGET_NPC1     = new ResourceLocation(ASSET_BASE + "targetnpc1.png");
    public static final ResourceLocation TEX_TARGET_NPC2     = new ResourceLocation(ASSET_BASE + "targetnpc2.png");
    public static final ResourceLocation TEX_TARGET_PLAYERS1 = new ResourceLocation(ASSET_BASE + "targetplayers1.png");
    public static final ResourceLocation TEX_TARGET_PLAYERS2 = new ResourceLocation(ASSET_BASE + "targetplayers2.png");

    // Rainbow / decorative
    public static final ResourceLocation TEX_RAINBOW_1 = new ResourceLocation(ASSET_BASE + "rainbow_1.png");
    public static final ResourceLocation TEX_RAINBOW_2 = new ResourceLocation(ASSET_BASE + "rainbow_2.png");
    public static final ResourceLocation TEX_RAINBOW_3 = new ResourceLocation(ASSET_BASE + "rainbow_3.png");
    public static final ResourceLocation TEX_RAINBOW_4 = new ResourceLocation(ASSET_BASE + "rainbow_4.png");

    public static final ResourceLocation TEX_LEGIT = new ResourceLocation(ASSET_BASE + "legit.png");

    // ---- Layout Constants ----
    private static final int PANEL_WIDTH = 320;
    private static final int SIDEBAR_WIDTH = 48;
    private static final int MODULE_HEIGHT = 32;
    private static final int HEADER_HEIGHT = 36;
    private static final int BORDER_RADIUS = 6;
    private static final int COLOR_ENABLED = 0xFF4B9EFF;   // Vape blue
    private static final int COLOR_DISABLED = 0xFF6B6B6B;
    private static final int COLOR_HOVER = 0xFF3A3A3A;
    private static final int COLOR_PANEL_BG = 0xE0101010;
    private static final int COLOR_SIDEBAR_BG = 0xE0181818;
    private static final int COLOR_HEADER_BG = 0xE0151515;
    private static final int COLOR_TEXT = 0xFFDDDDDD;
    private static final int COLOR_TEXT_DIM = 0xFF888888;
    private static final int COLOR_ACCENT = 0xFF4B9EFF;
    private static final int COLOR_BORDER = 0xFF2A2A2A;
    private static final int CLOSE_BTN_SIZE = 14;

    // ---- State ----
    private Category selectedCategory = Category.COMBAT;
    private int scrollOffset = 0;
    private int maxScroll = 0;
    private boolean bindingModule = false;
    private Module bindingTarget = null;
    private int hoveredModule = -1;
    private float animTimer = 0.0F;

    // Cached category icon mapping
    private static final ResourceLocation[] CATEGORY_ICONS = {
        TEX_BLATANT_ICON,    // COMBAT
        TEX_WORLD_ICON,      // MOVEMENT
        TEX_RENDER_ICON,     // RENDER
        TEX_INVENTORY_ICON,  // PLAYER
        TEX_UTILITY_ICON,    // UTILS
        TEX_TARGET_INFO,     // TARGETS
        TEX_WARNING,         // EXPLOITS
        TEX_GUI_SETTINGS,    // GUI
        null                 // HIDDEN
    };

    // Category tab textures for selected state
    private static final ResourceLocation[] CATEGORY_TABS = {
        TEX_BLOCKED_TAB,     // COMBAT (blatant)
        TEX_LEGIT_TAB,       // MOVEMENT (legit-style)
        TEX_RENDER_TAB,      // RENDER
        TEX_OVERLAYS_TAB,    // PLAYER
        TEX_FRIENDS_TAB,     // UTILS
        TEX_TARGETS_TAB,     // TARGETS
        TEX_BLOCKED_TAB,     // EXPLOITS
        TEX_ALLOWED_TAB,     // GUI
        null                 // HIDDEN
    };

    public GuiNightVapeV2() {
    }

    @Override
    public void initGui() {
        super.initGui();
        this.scrollOffset = 0;
    }

    @Override
    public void updateScreen() {
        animTimer += 0.02F;
        if (animTimer > 1.0F) animTimer = 1.0F;
    }

    // ===========================
    //  MAIN DRAW METHOD
    // ===========================

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        // Semi-transparent dark background over the game
        drawRect(0, 0, width, height, 0xB0000000);

        // Calculate panel position (centered horizontally)
        int panelX = (width - PANEL_WIDTH) / 2;
        int panelY = Math.max(20, (height - 400) / 2);
        int panelH = Math.min(400, height - 40);

        // Draw main panel background
        drawRoundedRect(panelX, panelY, panelX + PANEL_WIDTH, panelY + panelH, BORDER_RADIUS, COLOR_PANEL_BG);
        drawRoundedRectOutline(panelX, panelY, panelX + PANEL_WIDTH, panelY + panelH, BORDER_RADIUS, COLOR_BORDER);

        // Draw header bar
        drawRect(panelX + 1, panelY + 1, panelX + PANEL_WIDTH - 1, panelY + HEADER_HEIGHT, COLOR_HEADER_BG);

        // Draw header content
        drawHeader(panelX, panelY, mouseX, mouseY);

        // Draw category sidebar
        drawSidebar(panelX, panelY + HEADER_HEIGHT, panelH - HEADER_HEIGHT, mouseX, mouseY);

        // Draw module list
        drawModuleList(panelX + SIDEBAR_WIDTH, panelY + HEADER_HEIGHT,
                PANEL_WIDTH - SIDEBAR_WIDTH, panelH - HEADER_HEIGHT, mouseX, mouseY);

        // Draw Vape logo / branding at bottom of sidebar
        drawBranding(panelX, panelY + panelH);

        // Draw binding overlay
        if (bindingModule != null && bindingTarget != null) {
            drawBindOverlay(mouseX, mouseY);
        }
    }

    // ===========================
    //  HEADER
    // ===========================

    private void drawHeader(int panelX, int panelY, int mouseX, int mouseY) {
        FontRenderer fr = fontRendererObj;
        int hx = panelX + 8;
        int hy = panelY + (HEADER_HEIGHT - fr.FONT_HEIGHT) / 2;

        // "Night Vape V2" title
        fr.drawStringWithShadow("Night Vape V2", hx, hy, COLOR_ACCENT);

        // Version tag
        String ver = "v2.0.0";
        int verW = fr.getStringWidth(ver);
        fr.drawStringWithShadow(ver, panelX + PANEL_WIDTH - verW - 30, hy, COLOR_TEXT_DIM);

        // Close button
        int closeX = panelX + PANEL_WIDTH - CLOSE_BTN_SIZE - 6;
        int closeY = panelY + (HEADER_HEIGHT - CLOSE_BTN_SIZE) / 2;
        boolean closeHover = mouseX >= closeX && mouseX <= closeX + CLOSE_BTN_SIZE
                && mouseY >= closeY && mouseY <= closeY + CLOSE_BTN_SIZE;

        if (closeHover) {
            drawRect(closeX - 2, closeY - 2, closeX + CLOSE_BTN_SIZE + 2, closeY + CLOSE_BTN_SIZE + 2, 0x30FFFFFF);
        }

        // Draw X using lines instead of texture for reliability
        int cx = closeX + CLOSE_BTN_SIZE / 2;
        int cy = closeY + CLOSE_BTN_SIZE / 2;
        int half = 4;
        drawHorizontalLine(cx - half, cx + half, cy, closeHover ? 0xFFFF4444 : 0xFFAAAAAA);
        drawHorizontalLine(cx - half, cx + half, cy, closeHover ? 0xFFFF4444 : 0xFFAAAAAA);

        // Line rendering via thin rects
        int lineColor = closeHover ? 0xFFFF4444 : 0xFFAAAAAA;
        drawRect(cx - half, cy - 1, cx + half + 1, cy + 1, lineColor);
        drawRect(cx - 1, cy - half, cx + 1, cy + half + 1, lineColor);

        // Thin separator line under header
        drawRect(panelX + 1, panelY + HEADER_HEIGHT, panelX + PANEL_WIDTH - 1, panelY + HEADER_HEIGHT + 1, COLOR_BORDER);
    }

    // ===========================
    //  SIDEBAR (Category Tabs)
    // ===========================

    private void drawSidebar(int x, int y, int h, int mouseX, int mouseY) {
        // Sidebar background
        drawRect(x, y, x + SIDEBAR_WIDTH, y + h, COLOR_SIDEBAR_BG);
        drawRect(x + SIDEBAR_WIDTH - 1, y, x + SIDEBAR_WIDTH, y + h, COLOR_BORDER);

        ModuleManager mm = ModuleManager.getInstance();
        List<Category> cats = mm.getActiveCategories();
        int tabH = Math.min(40, (h - 8) / cats.size());
        int tabY = y + 4;

        for (int i = 0; i < cats.size(); i++) {
            Category cat = cats.get(i);
            int tabX = x + 4;
            int tabW = SIDEBAR_WIDTH - 8;
            int catIdx = cat.ordinal();

            boolean hovered = mouseX >= x && mouseX <= x + SIDEBAR_WIDTH
                    && mouseY >= tabY && mouseY <= tabY + tabH;
            boolean selected = cat == selectedCategory;

            // Tab background
            if (selected) {
                drawRoundedRect(tabX, tabY, tabX + tabW, tabY + tabH, 4, 0xFF2C5F9B);
                // Accent bar on left edge
                drawRect(tabX, tabY + 4, tabX + 2, tabY + tabH - 4, COLOR_ACCENT);
            } else if (hovered) {
                drawRoundedRect(tabX, tabY, tabX + tabW, tabY + tabH, 4, COLOR_HOVER);
            }

            // Category icon (draw texture if available)
            if (catIdx < CATEGORY_ICONS.length && CATEGORY_ICONS[catIdx] != null) {
                tryDrawTexture(CATEGORY_ICONS[catIdx], tabX + tabW / 2 - 10, tabY + 2, 20, tabH - 4);
            }

            // Category abbreviation below icon
            FontRenderer fr = fontRendererObj;
            String abbr = cat.getDisplayName().substring(0, Math.min(3, cat.getDisplayName().length()));
            int abbrW = fr.getStringWidth(abbr);
            fr.drawString(abbr, tabX + tabW / 2 - abbrW / 2, tabY + tabH - 12, selected ? COLOR_ACCENT : COLOR_TEXT_DIM);

            tabY += tabH + 2;
        }
    }

    // ===========================
    //  MODULE LIST
    // ===========================

    private void drawModuleList(int x, int y, int w, int h, int mouseX, int mouseY) {
        ModuleManager mm = ModuleManager.getInstance();
        List<Module> mods = mm.getModules(selectedCategory);

        // Clip region for scrolling
        int listTop = y + 4;
        int listH = h - 8;
        int itemH = MODULE_HEIGHT;

        // Calculate scroll bounds
        int totalContentH = mods.size() * itemH;
        maxScroll = Math.max(0, totalContentH - listH);

        int drawY = listTop - scrollOffset;
        hoveredModule = -1;

        for (int i = 0; i < mods.size(); i++) {
            Module mod = mods.get(i);
            int itemTop = drawY + i * itemH;
            int itemBot = itemTop + itemH - 2;

            // Skip items outside visible area
            if (itemBot < listTop || itemTop > listTop + listH) {
                continue;
            }

            int mx = x + 6;
            int mw = w - 12;

            boolean hovered = mouseX >= mx && mouseX <= mx + mw
                    && mouseY >= itemTop && mouseY <= itemBot;
            if (hovered) {
                hoveredModule = i;
            }

            // Module row background
            if (hovered) {
                drawRoundedRect(mx, itemTop, mx + mw, itemBot, 4, 0x25FFFFFF);
            }

            // Toggle indicator (pill shape on the left)
            int pillX = mx + 6;
            int pillY = itemTop + (itemH - 2 - 10) / 2;
            int pillW = 28;
            int pillH = 10;
            if (mod.isEnabled()) {
                drawRoundedRect(pillX, pillY, pillX + pillW, pillY + pillH, 5, COLOR_ENABLED);
                // Filled circle
                drawRoundedRect(pillX + pillW - 12, pillY + 1, pillX + pillW - 2, pillY + pillH - 1, 4, 0xFFFFFFFF);
            } else {
                drawRoundedRect(pillX, pillY, pillX + pillW, pillY + pillH, 5, 0xFF333333);
                drawRoundedRect(pillX + 2, pillY + 1, pillX + 12, pillY + pillH - 1, 4, 0xFF666666);
            }

            // Module name
            FontRenderer fr = fontRendererObj;
            int textX = pillX + pillW + 10;
            int textY = itemTop + (itemH - 2 - fr.FONT_HEIGHT) / 2;
            fr.drawStringWithShadow(mod.getName(), textX, textY, mod.isEnabled() ? COLOR_TEXT : COLOR_TEXT_DIM);

            // Bind label on the right
            String bindText = "[" + mod.getKeyName() + "]";
            int bindW = fr.getStringWidth(bindText);
            int bindX = mx + mw - bindW - 8;
            fr.drawString(bindText, bindX, textY, 0xFF555555);

            // Separator line
            if (i < mods.size() - 1) {
                drawRect(mx + 4, itemBot, mx + mw - 4, itemBot + 1, 0x15FFFFFF);
            }
        }

        // (Manual clipping: items outside visible area are already skipped above)

        // Scrollbar
        if (maxScroll > 0) {
            int scrollBarH = Math.max(20, (int) ((float) listH / totalContentH * listH));
            int scrollBarY = listTop + (int) ((float) scrollOffset / maxScroll * (listH - scrollBarH));
            drawRoundedRect(x + w - 4, scrollBarY, x + w, scrollBarY + scrollBarH, 2, 0x40FFFFFF);
        }

        // "No modules" placeholder
        if (mods.isEmpty()) {
            FontRenderer fr = fontRendererObj;
            String msg = "No modules in " + selectedCategory.getDisplayName();
            int msgW = fr.getStringWidth(msg);
            fr.drawStringWithShadow(msg, x + (w - msgW) / 2, y + h / 2, COLOR_TEXT_DIM);
        }
    }

    // ===========================
    //  BIND OVERLAY
    // ===========================

    private void drawBindOverlay(int mouseX, int mouseY) {
        int boxW = 200;
        int boxH = 60;
        int boxX = (width - boxW) / 2;
        int boxY = (height - boxH) / 2;

        drawRoundedRect(boxX, boxY, boxX + boxW, boxY + boxH, 6, 0xE01A1A1A);
        drawRoundedRectOutline(boxX, boxY, boxX + boxW, boxY + boxH, 6, COLOR_ACCENT);

        FontRenderer fr = fontRendererObj;
        String line1 = "Press a key to bind";
        String line2 = bindingTarget.getName();
        int w1 = fr.getStringWidth(line1);
        int w2 = fr.getStringWidth(line2);
        fr.drawCenteredString(fr, line1, boxX + boxW / 2, boxY + 10, COLOR_TEXT);
        fr.drawCenteredString(fr, line2, boxX + boxW / 2, boxY + 28, COLOR_ACCENT);

        String cancelHint = "ESC to cancel";
        int w3 = fr.getStringWidth(cancelHint);
        fr.drawString(cancelHint, boxX + boxW / 2 - w3 / 2, boxY + 44, COLOR_TEXT_DIM);
    }

    // ===========================
    //  BRANDING
    // ===========================

    private void drawBranding(int panelX, int panelY) {
        // Small "NV2" text at bottom center of the panel
        FontRenderer fr = fontRendererObj;
        String brand = "\u00a77Night Vape \u00a7bV2";
        int bw = fr.getStringWidth(brand);
        // Draw just below the panel
        fr.drawString(brand, panelX + (PANEL_WIDTH - bw) / 2, panelY + 6, 0xFF444444);
    }

    // ===========================
    //  INPUT HANDLING
    // ===========================

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);

        // If in bind mode, handle key binding
        if (bindingModule) {
            return;
        }

        int panelX = (width - PANEL_WIDTH) / 2;
        int panelY = Math.max(20, (height - 400) / 2);
        int panelH = Math.min(400, height - 40);

        // Check close button
        int closeX = panelX + PANEL_WIDTH - CLOSE_BTN_SIZE - 6;
        int closeY = panelY + (HEADER_HEIGHT - CLOSE_BTN_SIZE) / 2;
        if (mouseX >= closeX && mouseX <= closeX + CLOSE_BTN_SIZE
                && mouseY >= closeY && mouseY <= closeY + CLOSE_BTN_SIZE) {
            mc.displayGuiScreen(null);
            return;
        }

        // Check category sidebar clicks
        int sidebarX = panelX;
        int sidebarY = panelY + HEADER_HEIGHT;
        int sidebarH = panelH - HEADER_HEIGHT;

        ModuleManager mm = ModuleManager.getInstance();
        List<Category> cats = mm.getActiveCategories();
        int tabH = Math.min(40, (sidebarH - 8) / cats.size());
        int tabY = sidebarY + 4;

        for (int i = 0; i < cats.size(); i++) {
            if (mouseX >= sidebarX && mouseX <= sidebarX + SIDEBAR_WIDTH
                    && mouseY >= tabY && mouseY <= tabY + tabH) {
                selectedCategory = cats.get(i);
                scrollOffset = 0;
                return;
            }
            tabY += tabH + 2;
        }

        // Check module list clicks
        int listX = panelX + SIDEBAR_WIDTH;
        int listY = panelY + HEADER_HEIGHT + 4;
        int listW = PANEL_WIDTH - SIDEBAR_WIDTH;
        int listH = panelH - HEADER_HEIGHT - 8;

        List<Module> mods = mm.getModules(selectedCategory);

        for (int i = 0; i < mods.size(); i++) {
            int itemTop = listY + i * MODULE_HEIGHT - scrollOffset;
            int itemBot = itemTop + MODULE_HEIGHT - 2;

            if (mouseX >= listX + 6 && mouseX <= listX + listW - 6
                    && mouseY >= itemTop && mouseY <= itemBot) {
                if (mouseButton == 0) {
                    // Left click - toggle module
                    mods.get(i).toggle();
                } else if (mouseButton == 2) {
                    // Middle click - enter bind mode
                    bindingModule = true;
                    bindingTarget = mods.get(i);
                }
                return;
            }
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (bindingModule && bindingTarget != null) {
            if (keyCode == 1) {
                // ESC - cancel binding
                bindingModule = false;
                bindingTarget = null;
            } else {
                bindingTarget.setKeybind(keyCode);
                bindingModule = false;
                bindingTarget = null;
            }
            return;
        }

        // ESC closes the GUI
        if (keyCode == 1) {
            mc.displayGuiScreen(null);
            return;
        }

        super.keyTyped(typedChar, keyCode);
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        super.mouseReleased(mouseX, mouseY, state);
    }

    /**
     * Handle scroll wheel for module list.
     */
    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int scroll = net.lax1dude.eaglercraft.v1_8.Mouse.getEventDWheel();
        if (scroll != 0) {
            scrollOffset -= scroll / 120 * MODULE_HEIGHT;
            if (scrollOffset < 0) scrollOffset = 0;
            if (scrollOffset > maxScroll) scrollOffset = maxScroll;
        }
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    // ===========================
    //  DRAWING HELPERS
    // ===========================

    /**
     * Draws a rounded rectangle filled with the given color.
     */
    private void drawRoundedRect(int x1, int y1, int x2, int y2, int radius, int color) {
        if (x2 < x1) { int t = x1; x1 = x2; x2 = t; }
        if (y2 < y1) { int t = y1; y1 = y2; y2 = t; }

        float a = (float)(color >> 24 & 255) / 255.0F;
        float r = (float)(color >> 16 & 255) / 255.0F;
        float g = (float)(color >> 8 & 255) / 255.0F;
        float b = (float)(color & 255) / 255.0F;

        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(RealOpenGLEnums.GL_SRC_ALPHA, RealOpenGLEnums.GL_ONE_MINUS_SRC_ALPHA,
                RealOpenGLEnums.GL_ONE, RealOpenGLEnums.GL_ZERO);
        GlStateManager.color(r, g, b, a);

        Tessellator tessellator = Tessellator.getInstance();
        net.minecraft.client.renderer.WorldRenderer wr = tessellator.getBuffer();

        // Center rectangle
        wr.begin(7, DefaultVertexFormats.POSITION);
        wr.pos(x1 + radius, y2, 0).endVertex();
        wr.pos(x2 - radius, y2, 0).endVertex();
        wr.pos(x2 - radius, y1, 0).endVertex();
        wr.pos(x1 + radius, y1, 0).endVertex();
        tessellator.draw();

        // Left rectangle
        wr.begin(7, DefaultVertexFormats.POSITION);
        wr.pos(x1, y2 - radius, 0).endVertex();
        wr.pos(x1 + radius, y2 - radius, 0).endVertex();
        wr.pos(x1 + radius, y1 + radius, 0).endVertex();
        wr.pos(x1, y1 + radius, 0).endVertex();
        tessellator.draw();

        // Right rectangle
        wr.begin(7, DefaultVertexFormats.POSITION);
        wr.pos(x2 - radius, y2 - radius, 0).endVertex();
        wr.pos(x2, y2 - radius, 0).endVertex();
        wr.pos(x2, y1 + radius, 0).endVertex();
        wr.pos(x2 - radius, y1 + radius, 0).endVertex();
        tessellator.draw();

        // Corners (quarter circles approximated with small quads)
        drawCorner(wr, tessellator, x1 + radius, y1 + radius, radius, 0, 0);
        drawCorner(wr, tessellator, x2 - radius, y1 + radius, radius, 1, 0);
        drawCorner(wr, tessellator, x2 - radius, y2 - radius, radius, 1, 1);
        drawCorner(wr, tessellator, x1 + radius, y2 - radius, radius, 0, 1);

        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    /**
     * Draws a single rounded corner as a triangle fan approximation.
     * quadrantX/Y: 0=left/top, 1=right/bottom
     */
    private void drawCorner(net.minecraft.client.renderer.WorldRenderer wr, Tessellator tess,
                            int cx, int cy, int radius, int qx, int qy) {
        int segments = 4;
        float step = (float) (Math.PI / 2.0 / segments);
        float startAngle = (float) (Math.PI / 2.0 * (1 + qy) + Math.PI * qx);

        for (int i = 0; i < segments; i++) {
            float a1 = startAngle + step * i;
            float a2 = startAngle + step * (i + 1);
            float x1 = cx + (float) Math.cos(a1) * radius;
            float y1 = cy + (float) Math.sin(a1) * radius;
            float x2 = cx + (float) Math.cos(a2) * radius;
            float y2 = cy + (float) Math.sin(a2) * radius;

            wr.begin(7, DefaultVertexFormats.POSITION);
            wr.pos(cx, cy, 0).endVertex();
            wr.pos(x1, y1, 0).endVertex();
            wr.pos(x2, y2, 0).endVertex();
            tessellator.draw();
        }
    }

    /**
     * Draws a rounded rectangle outline.
     */
    private void drawRoundedRectOutline(int x1, int y1, int x2, int y2, int radius, int color) {
        // Top edge
        drawRect(x1 + radius, y1, x2 - radius, y1 + 1, color);
        // Bottom edge
        drawRect(x1 + radius, y2 - 1, x2 - radius, y2, color);
        // Left edge
        drawRect(x1, y1 + radius, x1 + 1, y2 - radius, color);
        // Right edge
        drawRect(x2 - 1, y1 + radius, x2, y2 - radius, color);
        // Corners (simplified - small squares)
        drawRect(x1, y1, x1 + radius, y1 + 1, color);
        drawRect(x2 - radius, y1, x2, y1 + 1, color);
        drawRect(x1, y2 - 1, x1 + radius, y2, color);
        drawRect(x2 - radius, y2 - 1, x2, y2, color);
        drawRect(x1, y1, x1 + 1, y1 + radius, color);
        drawRect(x2 - 1, y1, x2, y1 + radius, color);
        drawRect(x1, y2 - radius, x1 + 1, y2, color);
        drawRect(x2 - 1, y2 - radius, x2, y2, color);
    }

    /**
     * Tries to bind and draw a texture, catching any missing resource errors.
     */
    private void tryDrawTexture(ResourceLocation loc, int x, int y, int w, int h) {
        try {
            mc.getTextureManager().bindTexture(loc);
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            drawModalRectWithCustomSizedTexture(x, y, 0, 0, w, h, w, h);
        } catch (Exception e) {
            // Asset not available - skip silently
        }
    }


}