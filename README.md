# Player Skin Head - FancyMenu Addon

Version 1.0.4 (early element registration to fix saved layouts on cold startup).

A client-side Forge 1.20.1 addon for FancyMenu and optionally SpiffyHUD. It adds a native 2D element showing the local player's actual loaded skin, including an optional outer hat layer. It does not look up usernames or use Minotar, and does not bundle FancyMenu.

## Installation

- Minecraft 1.20.1, Forge 47.3.0 or newer, Java 21.
- FancyMenu 3.9.9 or later for the same Minecraft version, with its normal dependencies.
- SpiffyHUD 3.1.0 if editing the HUD (optional).
- Put the addon JAR in the client mods folder only. No server plugin or mod is required.

In the FancyMenu/SpiffyHUD layout editor add **Player Skin Head** (French: **Tête du joueur**). Move and resize it like an image element. Click the Skin Overlay Mode entry to cycle between Follow Minecraft Hat Setting (default), Force ON and Force OFF. The active mode is shown in the menu and persists in the layout. Older layouts migrate enabled overlays to Follow Minecraft Hat Setting and disabled overlays to Force OFF; other options use FancyMenu's native editor, including opacity, positioning, anchor, rotation, conditions and layer order. Save the layout as usual.

In game the element uses the current local player texture resolved by Minecraft. SkinsRestorer should work as long as it updates that texture; no additional integration is necessary. A default skin is shown outside the world. A single shared client-side cache refreshes the skin reference and local Hat preference at the end of each client tick (normally 20 times per second), including in menus. Rendering still occurs every frame. When no local player exists, the cache uses the default skin, so a previous session's skin is not retained beyond the next client tick. No texture copies or worker threads are created.

The element builder is registered during client mod construction, before FancyMenu's initial layout loading, rather than in queued client setup work. The skin cache remains initialized through client setup; no automatic FancyMenu reload is used.

## Build

Use JDK 21 and Gradle 8.8: `gradle clean build`. The output is `build/libs/player-skin-head-1.0.4.jar`. GitHub Actions checks compilation against FancyMenu 3.11.2, then builds against the minimum supported version (3.9.9) and uploads only the latter JAR as a single artifact. These are compile-time checks, not gameplay tests; future releases are not guaranteed compatible. Minecraft version upgrades require separate ports.

## Manual acceptance checks

1. Open a FancyMenu editor and a SpiffyHUD layout with the addon installed. Add the element, resize and anchor it. Test opacity, rotation and layer order with a frame on top.
2. Save, reopen the editor and fully restart Minecraft with the saved layout already installed. Join a world/server without manually reloading FancyMenu; verify the head is present and all options persist.
3. Join the server using a restored custom skin; compare the face against the rendered player. Change skin, respawn, reconnect, and switch server; check the face follows the actual skin when Minecraft updates it.
4. With a skin that has visible hat pixels, toggle Minecraft Options > Skin Customization > Hat while the HUD is visible. In Follow Minecraft mode verify ON/OFF changes by the next client tick. Cycle to Force ON and check the overlay stays visible with Hat OFF. Cycle to Force OFF and check it stays hidden with Hat ON. Check that the menu label updates, undo/redo works, and the mode persists after saving and reopening. Load an older layout with its overlay disabled and verify it migrates to Force OFF. Check transparent overlay pixels, GUI scale, and that other HUD elements keep their colors.
5. Repeat with a default skin and the newer FancyMenu build. Check the client logs for errors.
6. Test with multiple head elements, high FPS, the skin options menu (including a paused single-player game), disconnect to the title screen, then reconnect with a different skin. Check that the shared cache refreshes without retaining the old player's skin and that all three modes still work.
