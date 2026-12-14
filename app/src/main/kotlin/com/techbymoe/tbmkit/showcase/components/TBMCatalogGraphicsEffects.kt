package com.techbymoe.tbmkit.showcase.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.animations.TBMBlurFade
import com.techbymoe.tbmkit.animations.haptics.TBMHapticStyle
import com.techbymoe.tbmkit.animations.haptics.rememberTBMHaptics
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.effects.glass.TBMGlassCard
import com.techbymoe.tbmkit.effects.glass.TBMGlassContainer
import com.techbymoe.tbmkit.effects.glow.tbmGlow
import com.techbymoe.tbmkit.effects.noise.tbmNoiseOverlay
import com.techbymoe.tbmkit.effects.shadow.tbmShadow
import com.techbymoe.tbmkit.graphics.gradient.TBMLinearGradient
import com.techbymoe.tbmkit.graphics.gradient.TBMMeshGradient
import com.techbymoe.tbmkit.graphics.shapes.TBMRoundedRectangle
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIconWeight
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.icons.TBMSymbols

internal val GraphicsCatalogEntries: List<TBMComponentCatalogEntry> = listOf(
    TBMComponentCatalogEntry(
        id = "shapes-gradients",
        name = "TBMRoundedRectangle + gradients",
        category = "Graphics",
        description = "Fillable shape views (TBMRectangle/RoundedRectangle/Circle/Ellipse/Capsule) paired with Linear/Radial/Angular gradient brushes.",
        usageCode = """
            TBMRoundedRectangle(
                cornerRadius = 16.dp,
                fill = TBMLinearGradient(listOf(colors.systemBlue, colors.systemPurple)),
            )
        """.trimIndent(),
        accessibilityNotes = "A pure decorative shape — wrap it with Modifier.semantics if it's conveying information, not just color.",
        preview = {
            TBMRoundedRectangle(
                cornerRadius = 16.dp,
                modifier = Modifier.size(80.dp),
                fill = TBMLinearGradient(listOf(TBMTheme.colors.systemBlue, TBMTheme.colors.systemPurple)),
            )
        },
    ),
    TBMComponentCatalogEntry(
        id = "mesh-gradient",
        name = "TBMMeshGradient",
        category = "Graphics",
        description = "A bilinear-interpolated control-point grid gradient — Compose has no built-in equivalent, so this blends a small bitmap and lets GPU bilinear filtering smooth the upscale.",
        usageCode = """
            TBMMeshGradient(
                width = 2, height = 2,
                colors = listOf(blue, pink, teal, yellow),
            )
        """.trimIndent(),
        accessibilityNotes = "Purely decorative background content.",
        preview = {
            TBMMeshGradient(
                width = 2,
                height = 2,
                colors = listOf(TBMTheme.colors.systemBlue, TBMTheme.colors.systemPink, TBMTheme.colors.systemTeal, TBMTheme.colors.systemYellow),
                modifier = Modifier.fillMaxWidth().height(80.dp),
            )
        },
    ),
    TBMComponentCatalogEntry(
        id = "icons",
        name = "TBMIcons",
        category = "Graphics",
        description = "81 real vector icons (lines/arcs/paths on Canvas, not bitmaps) across all 16 required categories, with a weight scale and outline/filled variants.",
        usageCode = """
            TBMIcon(TBMIcons.SystemSettings.Gear, tint = colors.accent)
        """.trimIndent(),
        accessibilityNotes = "Pass contentDescription to TBMIcon for any icon conveying meaning on its own, not just decoration.",
        preview = {
            androidx.compose.foundation.layout.Row(horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(12.dp)) {
                TBMIcon(TBMIcons.SystemSettings.Gear, tint = TBMTheme.colors.accent)
                TBMIcon(TBMIcons.Communication.Mail, tint = TBMTheme.colors.accent)
                TBMIcon(TBMIcons.Health.Heart, tint = TBMTheme.colors.accent)
                TBMIcon(TBMIcons.Productivity.Star, tint = TBMTheme.colors.accent)
            }
        },
    ),
)

internal val EffectsCatalogEntries: List<TBMComponentCatalogEntry> = listOf(
    TBMComponentCatalogEntry(
        id = "glass-card",
        name = "TBMGlassCard",
        category = "Effects",
        description = "A frosted card with real backdrop blur — built on Compose UI 1.7's GraphicsLayer capture, genuinely sampling whatever is behind it, not a foreground-blur stand-in. Needs an ancestor TBMGlassContainer to sample a real backdrop.",
        usageCode = """
            TBMGlassContainer(backdrop = { /* colorful content */ }) {
                TBMGlassCard { TBMText("Frosted") }
            }
        """.trimIndent(),
        accessibilityNotes = "A layout/visual container — accessibility semantics come from its content.",
        preview = {
            TBMGlassContainer(
                modifier = Modifier.fillMaxWidth().height(90.dp),
                backdrop = {
                    TBMMeshGradient(
                        width = 2,
                        height = 2,
                        colors = listOf(TBMTheme.colors.systemPurple, TBMTheme.colors.systemPink, TBMTheme.colors.systemBlue, TBMTheme.colors.systemTeal),
                        modifier = Modifier.fillMaxWidth().height(90.dp),
                    )
                },
            ) {
                TBMGlassCard(modifier = Modifier.size(width = 160.dp, height = 70.dp)) {
                    TBMText("Frosted", style = TBMTheme.typography.headline)
                }
            }
        },
    ),
    TBMComponentCatalogEntry(
        id = "shadow-glow",
        name = "TBMShadow / TBMGlow",
        category = "Effects",
        description = "TBMShadow wraps Compose UI's own shadow modifier with iOS-appropriate defaults; TBMGlow is a real soft halo via BlurMaskFilter (API 1+, no RenderEffect fallback needed).",
        usageCode = """
            Modifier.tbmShadow(elevation = 12.dp, shape = shape)
            Modifier.tbmGlow(color = colors.systemBlue, radius = 24.dp)
        """.trimIndent(),
        accessibilityNotes = "Purely visual — no semantics of their own.",
        preview = {
            androidx.compose.foundation.layout.Row(horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(24.dp)) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .tbmShadow(elevation = 12.dp, shape = TBMTheme.shapes.medium)
                        .clip(TBMTheme.shapes.medium)
                        .background(TBMTheme.colors.secondaryBackground),
                )
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .tbmGlow(color = TBMTheme.colors.systemBlue, radius = 20.dp, cornerRadius = 16.dp)
                        .clip(TBMContinuousRoundedCornerShape(16.dp))
                        .background(TBMTheme.colors.systemBlue),
                )
            }
        },
    ),
    TBMComponentCatalogEntry(
        id = "noise-overlay",
        name = "TBMNoiseOverlay",
        category = "Effects",
        description = "A procedurally generated, tiled grain texture — the fine noise real iOS materials carry to avoid a flat, banded look.",
        usageCode = "Modifier.tbmNoiseOverlay(opacity = 0.08f)",
        accessibilityNotes = "Purely decorative.",
        preview = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(TBMTheme.colors.systemIndigo)
                    .tbmNoiseOverlay(opacity = 0.1f),
            )
        },
    ),
)

internal val AnimationsCatalogEntries: List<TBMComponentCatalogEntry> = listOf(
    TBMComponentCatalogEntry(
        id = "blur-fade",
        name = "TBMBlurFade",
        category = "Animations",
        description = "An animated blur+fade — Compose Animation's transition system has no 'blur' primitive, so this toggles a real BlurEffect (API 31+) alongside opacity.",
        usageCode = "TBMBlurFade(visible = visible) { content() }",
        accessibilityNotes = "Content stays composed throughout — hide it from TalkBack explicitly if it shouldn't be reachable while faded out.",
        preview = {
            var visible by remember { mutableStateOf(true) }
            Box(contentAlignment = Alignment.Center) {
                TBMBlurFade(visible = visible) {
                    Box(modifier = Modifier.size(56.dp).background(TBMTheme.colors.systemPink, TBMContinuousRoundedCornerShape(14.dp)))
                }
            }
            TBMButton(text = "Toggle", style = TBMButtonStyle.Plain, onClick = { visible = !visible })
        },
    ),
    TBMComponentCatalogEntry(
        id = "haptics",
        name = "TBMHaptics",
        category = "Animations",
        description = "Real VibrationEffect amplitude/duration control across selection/light/medium/heavy/soft/rigid/success/warning/error — not Compose UI's own two-constant HapticFeedback abstraction.",
        usageCode = """
            val haptics = rememberTBMHaptics()
            haptics.perform(TBMHapticStyle.Success)
        """.trimIndent(),
        accessibilityNotes = "Haptics are a supplementary cue — never the only signal an action succeeded.",
        preview = {
            val haptics = rememberTBMHaptics()
            TBMButton(text = "Success haptic", style = TBMButtonStyle.Bordered, onClick = { haptics.perform(TBMHapticStyle.Success) })
        },
    ),
    TBMComponentCatalogEntry(
        id = "symbols",
        name = "TBMSymbols",
        category = "Graphics",
        description = "TBMKit's complete icon system — real Tabler Icons vector path data (MIT licensed), not a hand-illustrated subset. Type-safe (TBMSymbols.Heart) and SwiftUI-string (TBMIcon(\"heart.fill\")) lookup both resolve to the same TBMVectorIcon.",
        usageCode = """
            TBMIcon(TBMSymbols.Heart, filled = true, tint = colors.systemPink)
            TBMIcon("circle-check.fill", size = 28.dp)
        """.trimIndent(),
        accessibilityNotes = "Purely decorative by default (no contentDescription) — pass one explicitly when an icon is the only label for an action, the same rule TBMIconButton already enforces.",
        preview = {
            val colors = TBMTheme.colors
            val symbols = listOf(
                TBMSymbols.Heart, TBMSymbols.Search, TBMSymbols.Check,
                TBMSymbols.CircleCheck, TBMSymbols.Settings, TBMSymbols.Star,
            )
            Column(verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.md)) {
                TBMText("Outline", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)
                Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg)) {
                    symbols.forEach { TBMIcon(it, size = 28.dp, tint = colors.label) }
                }
                TBMText("Filled", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)
                Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg)) {
                    symbols.forEach { TBMIcon(it, size = 28.dp, filled = true, tint = colors.systemBlue) }
                }
                TBMText("Weights (UltraLight → Black), outline Heart", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)
                Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.md)) {
                    TBMIconWeight.entries.forEach { w -> TBMIcon(TBMSymbols.Heart, size = 26.dp, weight = w, tint = colors.systemRed) }
                }
                val openGallery = LocalTBMSymbolsGalleryOpener.current
                TBMButton(
                    text = "Browse all ${TBMSymbols.byName.size} icons",
                    style = TBMButtonStyle.Bordered,
                    onClick = openGallery,
                )
            }
        },
    ),
)
