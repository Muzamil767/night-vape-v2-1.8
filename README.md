# NightVapeV2 - EaglercraftX 1.8.8

VapeV4-style click GUI mod for EaglercraftX 1.8.8.

## How to Use
- Press **Right Shift** to open the click GUI

## Files
- `patches/` — Eaglercraft `.recreate.java` patch files (apply to EaglercraftX 1.8 source)
- `src/nightvapev2/` — Browseable mod source (Category, Module, ModuleManager, GuiNightVapeV2)
- `src/assets/nightvape2/gui/` — 63 GUI texture PNGs
- `patches/minecraft/net/minecraft/client/Minecraft.vapev2-hook.diff` — Patch snippet for Minecraft.java

## Apply to EaglercraftX 1.8
1. Clone [EaglercraftX 1.8 source](https://github.com/Eaglercraft-Archive/Eaglercraftx-1.8.8-src)
2. Copy `patches/minecraft/net/minecraft/client/nightvapev2/` into the EaglercraftX `patches/` dir
3. Apply `Minecraft.vapev2-hook.diff` to `patches/minecraft/net/minecraft/client/Minecraft.edit.java`
4. Copy `src/assets/nightvape2/` to EaglercraftX `sources/main/java/assets/nightvape2/`
5. Build with BuildTools

## Credits
- [EaglercraftX 1.8](https://github.com/Eaglercraft-Archive/Eaglercraftx-1.8.8-src) by lax1dude
- VapeV4 click GUI design