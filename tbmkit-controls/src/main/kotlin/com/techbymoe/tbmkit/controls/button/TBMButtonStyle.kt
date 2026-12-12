package com.techbymoe.tbmkit.controls.button

/**
 * Mirrors SwiftUI's `ButtonStyle`/`PrimitiveButtonStyle` catalog (section 4
 * of the spec). [Automatic] resolves to the same visuals as [Bordered] on
 * this platform — there's no per-platform ambiguity to resolve the way
 * `.automatic` has across iOS/watchOS/macOS.
 */
enum class TBMButtonStyle {
    Automatic,
    Plain,
    Borderless,
    Bordered,
    BorderedProminent,
    Tinted,
    Destructive,
    Glass,
    GlassProminent,
}
