package com.techbymoe.tbmkit.controls.button

/**
 * Mirrors SwiftUI's `ButtonBorderShape`. [Automatic] resolves to a full
 * [Capsule] — matching real iOS buttons' fully-rounded ends at every
 * control size — not [RoundedRectangle], which stays available for a
 * call site that explicitly wants that squarer look instead.
 */
enum class TBMButtonShape {
    Automatic,
    Capsule,
    RoundedRectangle,
    Circle,
}
