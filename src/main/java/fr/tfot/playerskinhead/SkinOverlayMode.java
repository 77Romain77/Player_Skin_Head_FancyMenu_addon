package fr.tfot.playerskinhead;

import java.util.Locale;

public enum SkinOverlayMode {
    FOLLOW_MINECRAFT,
    FORCE_ON,
    FORCE_OFF;

    public SkinOverlayMode next() {
        return switch (this) {
            case FOLLOW_MINECRAFT -> FORCE_ON;
            case FORCE_ON -> FORCE_OFF;
            case FORCE_OFF -> FOLLOW_MINECRAFT;
        };
    }

    public boolean isVisible(boolean minecraftHatEnabled) {
        return switch (this) {
            case FOLLOW_MINECRAFT -> minecraftHatEnabled;
            case FORCE_ON -> true;
            case FORCE_OFF -> false;
        };
    }

    public String translationKey() {
        return "playerskinhead.element.overlay_mode." + name().toLowerCase(Locale.ROOT);
    }

    public static SkinOverlayMode fromSaved(String mode, String legacyOverlay) {
        if (mode != null) {
            try {
                return valueOf(mode);
            } catch (IllegalArgumentException ignored) {
                return FOLLOW_MINECRAFT;
            }
        }
        return "false".equalsIgnoreCase(legacyOverlay) ? FORCE_OFF : FOLLOW_MINECRAFT;
    }
}
