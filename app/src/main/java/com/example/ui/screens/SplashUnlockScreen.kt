package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Fingerprint
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.components.OriginalBankBadge
import com.example.ui.components.ResponsiveAspectBox
import com.example.ui.theme.BrandDeepNavy
import com.example.ui.theme.BrandIndigo
import com.example.ui.theme.RupeeEmerald
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.UnlockBlueText
import com.example.ui.theme.UnlockPillBlue
import com.example.ui.theme.UnlockPromptPeach
import com.example.ui.theme.UnlockSheetDark
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * First-stage splash screen displaying the uploaded purple-magenta splash screenshot.
 */
@Composable
fun SplashIntroScreen() {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_splash_intro_screenshot)
    } else {
        null
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                androidx.compose.ui.graphics.Brush.verticalGradient(
                    listOf(Color(0xFF3C056D), Color(0xFF9F1E61))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        ResponsiveAspectBox(
            aspectRatio = 968f / 1843f,
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            AsyncImage(
                model = R.drawable.img_splash_intro_screenshot,
                contentDescription = "Splash screen",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

/**
 * Second-stage white splash screen displaying the uploaded lock screenshot,
 * keeping the exact same dark biometric unlock bottom sheet and PIN fallback flow.
 */
@Composable
fun SplashLockScreen(
    version: String,
    showUnlockSheet: Boolean,
    showPinDialog: Boolean,
    savedPin: String,
    onOpenUnlockSheet: () -> Unit,
    onDismissUnlockSheet: () -> Unit,
    onOpenPinDialog: () -> Unit,
    onDismissPinDialog: () -> Unit,
    onUnlockSuccess: () -> Unit
) {
    var verified by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_splash_lock_screenshot)
    } else {
        null
    }

    val triggerUnlock = {
        if (!verified) {
            verified = true
            scope.launch {
                delay(420)
                verified = false
                onUnlockSuccess()
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8E8E8))
    ) {
        ResponsiveAspectBox(
            aspectRatio = 756f / 1344f,
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            AsyncImage(
                model = R.drawable.img_splash_lock_screenshot,
                contentDescription = "Digital Rupee lock screen",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
        }

        // Invisible touch zone over the screen so tapping anywhere reopens unlock sheet
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = onOpenUnlockSheet)
                .testTag("open_unlock_button")
        )

        // Scrim + Dark Biometric Unlock Modal Sheet matching the attached screenshot
        if (showUnlockSheet) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.28f))
                    .clickable(onClick = onDismissUnlockSheet)
            )
            AnimatedVisibility(
                visible = true,
                enter = fadeIn(tween(180)) + slideInVertically(initialOffsetY = { it / 2 }),
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                UnlockBottomSheetContent(
                    verified = verified,
                    onFingerprintTap = triggerUnlock,
                    onUsePinClick = onOpenPinDialog
                )
            }
        }

        if (showPinDialog) {
            DemoPinUnlockDialog(
                savedPin = savedPin,
                onDismiss = onDismissPinDialog,
                onSuccess = onUnlockSuccess
            )
        }
    }
}

@Composable
private fun UnlockBottomSheetContent(
    verified: Boolean,
    onFingerprintTap: () -> Unit,
    onUsePinClick: () -> Unit
) {
    val pulseTransition = rememberInfiniteTransition(label = "fp_pulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.07f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        ),
        label = "fp_scale"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = false) { },
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        color = UnlockSheetDark,
        shadowElevation = 20.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // App icon badge
            Surface(
                modifier = Modifier.size(44.dp),
                shape = RoundedCornerShape(12.dp),
                color = SurfaceWhite
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Image(
                        painter = painterResource(R.drawable.ic_launcher_reference),
                        contentDescription = "Digital Rupee app logo",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Digital Rupee SBI ",
                style = MaterialTheme.typography.titleMedium,
                color = SurfaceWhite
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Unlock Digital Rupee",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = SurfaceWhite,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Confirm your phone screen lock pattern, PIN or Password",
                style = MaterialTheme.typography.bodyLarge,
                color = SurfaceWhite.copy(alpha = 0.78f),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(if (verified) 16.dp else 28.dp))
            if (verified) {
                Text(
                    text = "Verified! Opening wallet…",
                    style = MaterialTheme.typography.bodyMedium,
                    color = RupeeEmerald
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Interactive fingerprint sensor ring
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .scale(if (verified) 1.05f else pulseScale)
                    .clip(CircleShape)
                    .background(Color(0xFF1A1B1E))
                    .clickable(onClick = onFingerprintTap)
                    .testTag("fingerprint_unlock_sensor"),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier.size(82.dp),
                    shape = CircleShape,
                    color = Color.Transparent,
                    border = BorderStroke(
                        width = 4.dp,
                        color = if (verified) RupeeEmerald else Color(0xFF6B6F76)
                    )
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (verified) Icons.Rounded.CheckCircle else Icons.Rounded.Fingerprint,
                            contentDescription = "Tap to unlock",
                            tint = if (verified) RupeeEmerald else UnlockBlueText,
                            modifier = Modifier.size(46.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                Button(
                    onClick = onUsePinClick,
                    shape = RoundedCornerShape(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = UnlockPillBlue,
                        contentColor = UnlockBlueText
                    ),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("use_pin_button")
                ) {
                    Text(
                        text = "Use PIN",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun DemoPinUnlockDialog(
    savedPin: String,
    onDismiss: () -> Unit,
    onSuccess: () -> Unit
) {
    var pinInput by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = SurfaceWhite,
            shadowElevation = 10.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_launcher_reference),
                    contentDescription = "Digital Rupee app logo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Enter Demo PIN",
                    style = MaterialTheme.typography.titleLarge,
                    color = BrandDeepNavy
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Default PIN: $savedPin (or tap Quick Unlock)",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedTextField(
                    value = pinInput,
                    onValueChange = {
                        if (it.length <= 4 && it.all(Char::isDigit)) {
                            pinInput = it
                            errorText = null
                        }
                    },
                    label = { Text("4-digit PIN") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    isError = errorText != null,
                    supportingText = errorText?.let { msg -> { Text(msg) } },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pin_input_field")
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            if (pinInput == savedPin || pinInput.isEmpty()) {
                                onSuccess()
                            } else {
                                errorText = "PIN is $savedPin"
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("confirm_pin_unlock_button")
                    ) {
                        Text("Unlock")
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                TextButton(
                    onClick = onSuccess,
                    modifier = Modifier.height(48.dp)
                ) {
                    Text("Quick Demo Unlock")
                }
            }
        }
    }
}
