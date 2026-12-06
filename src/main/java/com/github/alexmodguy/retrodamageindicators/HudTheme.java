package com.github.alexmodguy.retrodamageindicators;

import java.util.Locale;

/**
 * Color themes for the hud indicator frame.
 * GOLD draws the original texture untouched (so resource packs that retexture the indicator keep working);
 * every other theme draws the frame-less base texture plus a grayscale frame texture tinted with the theme color.
 */
public enum HudTheme {
    GOLD(-1),
    SILVER(0xE6E8F0),
    RED(0xFF4A4A),
    BLUE(0x5A8CFF),
    GREEN(0x4CE07A),
    PURPLE(0xC07AFF),
    CYAN(0x5AF0F0),
    PINK(0xFF7AC8),
    DARK(0x6A6A78),
    CUSTOM(-1);

    private final int presetColor;

    HudTheme(int presetColor) {
        this.presetColor = presetColor;
    }

    public boolean isOriginal() {
        return this == GOLD;
    }

    /** RGB color the grayscale frame texture is tinted with. */
    public int frameColor() {
        return this == CUSTOM ? Config.INSTANCE.hudThemeCustomColor.get() & 0xFFFFFF : presetColor;
    }

    public String displayName() {
        String name = name().toLowerCase(Locale.ROOT);
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }
}
