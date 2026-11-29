package dev.surgelyrics.core;

/** One-click looks. Each preset only sets presentation and PvP-HUD options, never your Spotify/Surge accounts or tokens. */
public final class Presets {
    private Presets() {}

    public static final String[] NAMES = {"Clean", "Neon", "Cinema", "Retro", "PvP"};

    public static void apply(Settings s, int preset) {
        switch (preset) {
            case 0 -> {                                   // clean, calm, readable
                s.font = FontStyle.MODERN.ordinal(); s.colour = 0xFFFFFFFF; s.colour2 = 0xFF9CA3AF; s.gradientMode = 1;
                s.glowStrength = 25; s.depthStyle = 0; s.backdrop = 0; s.reflection = 0; s.sparkles = false; s.underline = false; s.waveAmp = 0;
                s.transition = 0; s.intensity = 0; s.uiTheme = 5; s.sizePercent = 100; s.opacity = 100;
            }
            case 1 -> {                                   // neon
                s.font = FontStyle.TECH.ordinal(); s.colour = 0xFF22D3EE; s.colour2 = 0xFFE879F9; s.gradientMode = 2; s.gradientSpeed = 5;
                s.glowStrength = 85; s.depthStyle = 2; s.backdrop = 0; s.reflection = 30; s.sparkles = true; s.underline = false; s.waveAmp = 0;
                s.transition = 2; s.intensity = 1; s.uiTheme = 2; s.sizePercent = 110;
            }
            case 2 -> {                                   // cinema
                s.font = FontStyle.ELEGANT.ordinal(); s.colour = 0xFFFDE68A; s.colour2 = 0xFFFFFFFF; s.gradientMode = 4; s.gradientSpeed = 3;
                s.glowStrength = 40; s.depthStyle = 0; s.backdrop = 2; s.reflection = 40; s.sparkles = false; s.underline = true; s.waveAmp = 0;
                s.transition = 1; s.intensity = 0; s.uiTheme = 5; s.sizePercent = 120; s.displayMode = 1;
            }
            case 3 -> {                                   // retro arcade
                s.font = FontStyle.PIXEL.ordinal(); s.colour = 0xFFA3E635; s.colour2 = 0xFF22D3EE; s.gradientMode = 6; s.gradientSpeed = 3;
                s.glowStrength = 0; s.depthStyle = 1; s.depthAmount = 3; s.lightAngle = 45; s.backdrop = 3; s.reflection = 0; s.sparkles = false;
                s.underline = true; s.waveAmp = 2; s.transition = 3; s.intensity = 2; s.uiTheme = 3; s.sizePercent = 100;
            }
            default -> {                                  // competitive: small quiet lyrics, PvP info on, lean visuals
                s.font = FontStyle.DEFAULT.ordinal(); s.colour = 0xFFFFFFFF; s.colour2 = 0xFF9CA3AF; s.gradientMode = 0;
                s.glowStrength = 0; s.depthStyle = 0; s.backdrop = 0; s.reflection = 0; s.sparkles = false; s.underline = false; s.waveAmp = 0;
                s.transition = 0; s.intensity = 0; s.uiTheme = 5; s.sizePercent = 70; s.anchor = 1; s.offX = 0; s.offY = 4; s.displayMode = 1;
                s.showBar = false; s.glassOpacity = 80;
                s.keys.on = true; s.cps.on = true; s.armor.on = true; s.target.on = true; s.effects.on = true; s.items.on = true;
                s.reach.on = true; s.combo.on = true; s.lowHealthWarn = true; s.lowArmorFlash = true;
                s.surgeProfile = "PVP"; s.surgeAdaptive = true; s.occludeMobs = true; s.occludeBlocks = true;
            }
        }
        s.clamp();
    }
}
