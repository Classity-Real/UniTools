package com.example.ui.theme

/**
 * Theme options exposed on the Settings screen.
 *
 * MATERIAL       - the default Material You dynamic palette from the wallpaper.
 * M3_EXPRESSIVE  - same family, bolder shapes, larger radii, springier motion.
 * MONO_CONSOLE   - flat dark surfaces tuned for long flash sessions.
 */
enum class AppTheme(
    val label: String,
    val description: String
) {
    M3_EXPRESSIVE(
        label = "Material 3 Expressive",
        description = "Calm, expressive shapes with compact controls (recommended)"
    ),
    MATERIAL(
        label = "Material You",
        description = "Dynamic colors from your wallpaper"
    ),
    MONO_CONSOLE(
        label = "Mono Console",
        description = "Flat dark surfaces for long flash sessions"
    );

    companion object {
        fun fromName(name: String?): AppTheme = when (name) {
            // Legacy value saved by earlier builds.
            "LIQUID_GLASS" -> MONO_CONSOLE
            null -> M3_EXPRESSIVE
            else -> entries.firstOrNull { it.name == name } ?: M3_EXPRESSIVE
        }
    }
}
