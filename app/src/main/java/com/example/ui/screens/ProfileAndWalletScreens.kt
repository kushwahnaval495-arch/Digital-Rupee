package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Autorenew
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material.icons.outlined.Password
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.AppScreen
import com.example.model.WalletUiState
import com.example.ui.components.ResponsiveAspectBox
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.RupeeEmerald
import com.example.ui.theme.RupeeEmeraldLight
import com.example.ui.theme.SurfaceSubtle
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

/**
 * Displays the uploaded Profile QR screenshot seamlessly at the top inside a scrollable
 * layout matching the video flow, revealing all 6 workable menu items below Share
 * (About Wallet, PIN Settings, Collect Digital Rupee, Auto Redeem, Change Language,
 * and Aadhaar Wallet) cleanly above the persistent bottom navigation bar.
 */
@Composable
fun ProfileScreen(
    uiState: WalletUiState,
    onBack: () -> Unit,
    onAboutWalletClick: () -> Unit,
    onPinSettingsClick: () -> Unit,
    onCollectClick: () -> Unit,
    onAutoRedeemClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onAadhaarWalletClick: () -> Unit,
    onNavigateScreen: (AppScreen) -> Unit = {},
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_profile_qr_screenshot)
    } else {
        null
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceWhite)
    ) {
        // Exact sampled top horizontal gradient extending cleanly behind the status bar
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.32f)
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                Color(0xFF5B197D),
                                Color(0xFF3C0D75),
                                Color(0xFF1C006E)
                            )
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.68f)
                    .background(SurfaceWhite)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(scrollState)
                .background(Color.Transparent),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Exact top 82% of img_profile_qr_screenshot (header, avatar, name, QR, Share button)
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
            ) {
                val contentWidth = maxWidth
                val fullImageHeight = contentWidth * (1344f / 756f)
                // Show clean portion ending on pure white just below the Share button
                val visibleHeight = fullImageHeight * 0.818f

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(visibleHeight)
                        .clipToBounds()
                ) {
                    AsyncImage(
                        model = R.drawable.img_profile_qr_screenshot,
                        contentDescription = "Profile QR screen",
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.FillWidth,
                        alignment = Alignment.TopCenter,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(fullImageHeight)
                    )

                    // Hit-zones aligned proportionally to the visible top 81.8% of the screenshot
                    Column(modifier = Modifier.fillMaxSize()) {
                        // Top header strip: Back button (0% - 10% of full image)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(fullImageHeight * 0.10f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .weight(0.36f)
                                    .clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null,
                                        onClick = onBack
                                    )
                                    .testTag("profile_back_button")
                            )
                            Spacer(modifier = Modifier.weight(0.64f))
                        }

                        // Spacer covering avatar, name, and QR card (10% - 72.5% of full image)
                        Spacer(modifier = Modifier.height(fullImageHeight * 0.625f))

                        // Share button hit-zone (72.5% - 81.8% of full image)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(fullImageHeight * 0.093f)
                        ) {
                            Spacer(modifier = Modifier.weight(0.22f))
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .weight(0.56f)
                                    .clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null,
                                        onClick = {
                                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                                type = "text/plain"
                                                putExtra(
                                                    Intent.EXTRA_TEXT,
                                                    "Digital Rupee Demo Wallet\nName: ${uiState.profile.fullName}\nMobile: ${uiState.profile.maskedMobile}\nWallet: ${uiState.profile.walletAddress}"
                                                )
                                            }
                                            context.startActivity(Intent.createChooser(sendIntent, "Share Wallet Info"))
                                        }
                                    )
                                    .testTag("profile_share_button")
                            )
                            Spacer(modifier = Modifier.weight(0.22f))
                        }
                    }
                }
            }

            // Clean white scrollable menu matching the video (00:18 - 00:24)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .background(SurfaceWhite)
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                ProfileMenuRow(
                    icon = Icons.Outlined.AccountBalanceWallet,
                    title = "About Wallet",
                    subtitle = "Wallet Details, Linked Bank Details",
                    tag = "menu_about_wallet",
                    onClick = onAboutWalletClick
                )
                ProfileDivider()
                ProfileMenuRow(
                    icon = Icons.Outlined.Password,
                    title = "PIN Settings",
                    subtitle = "Forgot Wallet PIN",
                    tag = "menu_pin_settings",
                    onClick = onPinSettingsClick
                )
                ProfileDivider()
                ProfileMenuRow(
                    icon = Icons.Outlined.QrCodeScanner,
                    title = "Collect Digital Rupee",
                    subtitle = null,
                    tag = "menu_collect_rupee",
                    onClick = onCollectClick
                )
                ProfileDivider()
                ProfileMenuRow(
                    icon = Icons.Outlined.Autorenew,
                    title = "Auto Redeem",
                    subtitle = if (uiState.autoRedeemEnabled) {
                        "Enabled • Redeems eligible tokens automatically"
                    } else {
                        "Automatically redeem tokens when eligible"
                    },
                    tag = "menu_auto_redeem",
                    onClick = onAutoRedeemClick
                )
                ProfileDivider()
                ProfileMenuRow(
                    icon = Icons.Outlined.Translate,
                    title = "Change Language",
                    subtitle = "Current: ${uiState.language.nativeLabel}",
                    tag = "menu_change_language",
                    onClick = onLanguageClick
                )
                ProfileDivider()
                ProfileMenuRow(
                    icon = Icons.Outlined.Fingerprint,
                    title = "Aadhaar Wallet",
                    subtitle = "Activate Aadhaar Linked Wallet",
                    tag = "menu_aadhaar_wallet",
                    onClick = onAadhaarWalletClick
                )

                // Breathing room so the bottom item clears the persistent WalletBottomNavBar
                Spacer(modifier = Modifier.height(108.dp))
                Spacer(modifier = Modifier.navigationBarsPadding())
            }
        }
    }
}

@Composable
private fun ProfileMenuRow(
    icon: ImageVector,
    title: String,
    subtitle: String?,
    tag: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 14.dp, horizontal = 4.dp)
            .testTag(tag),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(SurfaceSubtle),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = BrandPurple,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            )
            if (!subtitle.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = TextSecondary,
                        fontSize = 13.5.sp
                    )
                )
            }
        }
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = TextPrimary,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
private fun ProfileDivider() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 64.dp, end = 4.dp)
            .height(1.dp)
            .background(DividerSubtle)
    )
}

/**
 * Displays the uploaded Your Wallet / Account Details screenshot fitted responsively
 * for every mobile aspect ratio, with working Back and Activate Mobile Number hit-zones.
 */
@Composable
fun YourWalletScreen(
    uiState: WalletUiState,
    onBack: () -> Unit,
    onActivateMobile: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_your_wallet_screenshot)
    } else {
        null
    }

    Box(modifier = modifier.fillMaxSize()) {
        // Exact sampled horizontal purple gradient at top and pure white at bottom
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.28f)
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                Color(0xFF5908B7),
                                Color(0xFF4A0DC4),
                                Color(0xFF380BCF)
                            )
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.72f)
                    .background(Color(0xFFFEFEFE))
            )
        }

        ResponsiveAspectBox(
            aspectRatio = 941f / 1672f,
            verticalAlignment = Alignment.Top,
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            AsyncImage(
                model = R.drawable.img_your_wallet_screenshot,
                contentDescription = "Your Wallet account details",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )

            // Hit-zone overlays aligned proportionally to the screenshot UI (941x1672)
            Column(modifier = Modifier.fillMaxSize()) {
                // Top-left Back button (0% - 10% height, 0% - 36% width)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.10f)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.36f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onBack
                            )
                            .testTag("wallet_back_button")
                    )
                    Spacer(modifier = Modifier.weight(0.64f))
                }

                // Spacer covering header title and upper card text (10% - 38%)
                Spacer(modifier = Modifier.weight(0.28f))

                // Activate Mobile Number link hit-zone (38% - 44%)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.06f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(modifier = Modifier.weight(0.20f))
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.56f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onActivateMobile
                            )
                            .testTag("activate_mobile_button"),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (uiState.mobileActivated) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = RupeeEmeraldLight
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Activated",
                                        tint = RupeeEmerald,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = "Mobile Activated",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = RupeeEmerald,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.weight(0.24f))
                }

                // Remaining bottom space (44% - 100%)
                Spacer(modifier = Modifier.weight(0.56f))
            }
        }
    }
}
