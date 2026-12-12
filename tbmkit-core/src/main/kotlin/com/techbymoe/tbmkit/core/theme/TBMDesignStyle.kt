package com.techbymoe.tbmkit.core.theme

/**
 * The two visual generations TBMKit components render in, selected once
 * at the `TBMTheme` root and read by each component's drawing code.
 */
enum class TBMDesignStyle {
    /** Traditional SwiftUI / iOS 18-inspired appearance: flat fills, plain blur sheets. */
    Classic,

    /** Liquid Glass-inspired appearance: translucency, backdrop blur, specular highlights. */
    Glass,
}
