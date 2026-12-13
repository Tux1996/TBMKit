package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.inputs.textfield.TBMSecureField
import com.techbymoe.tbmkit.inputs.textfield.TBMTextField
import com.techbymoe.tbmkit.navigation.bar.TBMNavigationBar

/**
 * A full iOS-style "Login" layout demo (spec section 21): centered
 * branding, email/password fields, a prominent sign-in button, and
 * social-login alternatives — built entirely from TBMKit components.
 */
@Composable
fun TBMLoginLayoutScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("—") }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMNavigationBar(title = "Login", onBack = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(TBMTheme.spacing.xl),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            Box(
                modifier = Modifier.size(72.dp).clip(CircleShape).background(colors.accent),
                contentAlignment = Alignment.Center,
            ) {
                TBMIcon(TBMIcons.Development.Code, tint = androidx.compose.ui.graphics.Color.White, size = 36.dp)
            }
            TBMText("Welcome Back", style = TBMTheme.typography.title1, color = colors.label)
            TBMText("Sign in to continue to TechByMoe", style = TBMTheme.typography.subheadline, color = colors.secondaryLabel)

            TBMTextField(value = email, onValueChange = { email = it }, placeholder = "Email", modifier = Modifier.fillMaxWidth())
            TBMSecureField(value = password, onValueChange = { password = it }, placeholder = "Password", modifier = Modifier.fillMaxWidth())
            TBMButton(
                text = "Forgot password?",
                style = TBMButtonStyle.Plain,
                onClick = { status = "Forgot password tapped" },
                modifier = Modifier.fillMaxWidth(),
            )
            TBMButton(
                text = "Sign In",
                style = TBMButtonStyle.BorderedProminent,
                onClick = { status = "Signed in as ${email.ifBlank { "(empty)" }}" },
                modifier = Modifier.fillMaxWidth(),
            )
            TBMText("Status: $status", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm), modifier = Modifier.fillMaxWidth()) {
                TBMDivider(modifier = Modifier.weight(1f))
                TBMText("or continue with", style = TBMTheme.typography.footnote, color = colors.tertiaryLabel)
                TBMDivider(modifier = Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.md), modifier = Modifier.fillMaxWidth()) {
                TBMButton(text = "Apple", style = TBMButtonStyle.Bordered, onClick = { status = "Apple sign-in tapped" }, modifier = Modifier.weight(1f))
                TBMButton(text = "Google", style = TBMButtonStyle.Bordered, onClick = { status = "Google sign-in tapped" }, modifier = Modifier.weight(1f))
            }
            TBMText("Don't have an account? Sign Up", style = TBMTheme.typography.footnote, color = colors.accent)
        }
    }
}
