package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Visibility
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.AppScreen
import com.example.model.ContactPerson
import com.example.model.MerchantItem
import com.example.model.WalletUiState
import com.example.model.formatIndianAmount
import com.example.ui.theme.RupeeEmerald
import com.example.ui.theme.SurfaceWhite

/**
 * Displays the home reference edge-to-edge with proportional hit-zones for its actions and tabs.
 */
@Composable
fun HomeScreen(
    uiState: WalletUiState,
    onProfileClick: () -> Unit,
    onMyQrClick: () -> Unit,
    onLockClick: () -> Unit,
    onToggleBalance: () -> Unit,
    onSendClick: () -> Unit,
    onAddBalanceClick: () -> Unit,
    onWithdrawClick: () -> Unit,
    onAutoLoadToggle: (Boolean) -> Unit,
    onPromoCtaClick: (Int) -> Unit,
    onPersonClick: (ContactPerson) -> Unit,
    onMerchantClick: (MerchantItem) -> Unit,
    onNavigateScreen: (AppScreen) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_home_screenshot)
    } else {
        null
    }

    Box(modifier = modifier.fillMaxSize()) {
        // Exact sampled horizontal gradient at top & pure white at bottom for seamless edge-to-edge fit
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.45f)
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                Color(0xFF450B71),
                                Color(0xFF230F7E),
                                Color(0xFF04128D)
                            )
                        )
                    )
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.55f)
                    .background(SurfaceWhite)
            )
        }

        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = R.drawable.img_home_screenshot,
                contentDescription = "Home screen",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )

            // Proportional interactive hit-zones aligned precisely to img_home_screenshot (756x1344)
            Column(modifier = Modifier.fillMaxSize()) {
                // 0.00 - 0.115: Top header row (Profile avatar + Lock/Power icon)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.115f)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.17f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onProfileClick
                            )
                            .testTag("home_profile_avatar")
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.71f)
                            .clipToBounds()
                            .offset(y = 14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(24.dp)
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(
                                            Color(0xFF3D0B76),
                                            Color(0xFF0D1289)
                                        )
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Welcome ${uiState.profile.fullName}",
                                color = SurfaceWhite,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Start,
                                maxLines = 1,
                                softWrap = false,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 10.dp)
                                    .basicMarquee(
                                        iterations = Int.MAX_VALUE,
                                        initialDelayMillis = 700,
                                        repeatDelayMillis = 0
                                    )
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.12f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onLockClick
                            )
                            .testTag("home_lock_button")
                    )
                }

                // 0.115 - 0.215: My Wallet card (balance eye toggle) + My QR button
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.100f)
                ) {
                    Spacer(modifier = Modifier.weight(0.02f))
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.47f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onToggleBalance
                            )
                            .testTag("home_wallet_balance_toggle")
                    ) {
                        if (uiState.isBalanceVisible) {
                            Surface(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(start = 10.dp, bottom = 10.dp, end = 10.dp),
                                shape = RoundedCornerShape(10.dp),
                                color = Color(0xFF39147A)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "e₹ ${formatIndianAmount(uiState.balance)}",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            color = SurfaceWhite,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp
                                        ),
                                        maxLines = 1
                                    )
                                    Icon(
                                        imageVector = Icons.Rounded.Visibility,
                                        contentDescription = "Hide balance",
                                        tint = SurfaceWhite.copy(alpha = 0.9f),
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.weight(0.03f))
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.46f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onMyQrClick
                            )
                            .testTag("home_my_qr_button")
                    )
                    Spacer(modifier = Modifier.weight(0.02f))
                }

                // 0.215 - 0.255: Credit card notice strip
                Spacer(modifier = Modifier.weight(0.040f))

                // 0.255 - 0.375: Action buttons row (Send, Add Balance, Withdraw)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.120f)
                ) {
                    Spacer(modifier = Modifier.weight(0.03f))
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.30f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onSendClick
                            )
                            .testTag("home_send_button")
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.34f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onAddBalanceClick
                            )
                            .testTag("home_add_balance_button")
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.30f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = onWithdrawClick
                            )
                            .testTag("home_withdraw_button")
                    )
                    Spacer(modifier = Modifier.weight(0.03f))
                }

                // 0.375 - 0.455: Partner logo row
                Spacer(modifier = Modifier.weight(0.080f))

                // 0.455 - 0.595: Promo banner ("Enable now >")
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.140f)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { onPromoCtaClick(0) }
                        )
                        .testTag("home_promo_banner")
                )

                // 0.595 - 0.625: Pager indicator dots
                Spacer(modifier = Modifier.weight(0.030f))

                // 0.625 - 0.705: Auto Load Wallet toggle card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.080f)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = { onAutoLoadToggle(!uiState.autoLoadEnabled) }
                        )
                        .testTag("home_auto_load_toggle")
                ) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = 10.dp)
                            .background(SurfaceWhite)
                            .padding(horizontal = 6.dp, vertical = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(width = 40.dp, height = 22.dp)
                                .clip(RoundedCornerShape(50))
                                .background(
                                    if (uiState.autoLoadEnabled) {
                                        RupeeEmerald.copy(alpha = 0.30f)
                                    } else {
                                        Color(0xFFE0E0E6)
                                    }
                                )
                                .padding(2.dp),
                            contentAlignment = if (uiState.autoLoadEnabled) {
                                Alignment.CenterEnd
                            } else {
                                Alignment.CenterStart
                            }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(18.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (uiState.autoLoadEnabled) {
                                            RupeeEmerald
                                        } else {
                                            Color(0xFF8A8991)
                                        }
                                    )
                            )
                        }
                    }
                }

                // 0.705 - 0.745: "People" section title
                Spacer(modifier = Modifier.weight(0.040f))

                // 0.745 - 0.880: People card (first contact NA tile)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.135f)
                ) {
                    Spacer(modifier = Modifier.weight(0.02f))
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.24f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = {
                                    uiState.people.firstOrNull()?.let(onPersonClick) ?: onSendClick()
                                }
                            )
                            .testTag("home_person_first")
                    )
                    Spacer(modifier = Modifier.weight(0.74f))
                }

                // 0.880 - 0.920: Merchant heading (with raised QR FAB hit-zone overlap in center)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.040f)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.41f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = {
                                    uiState.merchants.firstOrNull()?.let(onMerchantClick) ?: onSendClick()
                                }
                            )
                            .testTag("home_merchant_section")
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.18f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = { onNavigateScreen(AppScreen.QR_SCANNER) }
                            )
                            .testTag("home_nav_scan_top")
                    )
                    Spacer(modifier = Modifier.weight(0.41f))
                }

                // 0.920 - 1.000: Baked-in Bottom Navigation Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.080f)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.21f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = { onNavigateScreen(AppScreen.HOME) }
                            )
                            .testTag("home_nav_home")
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.20f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = { onNavigateScreen(AppScreen.SUPPORT) }
                            )
                            .testTag("home_nav_support")
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.18f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = { onNavigateScreen(AppScreen.QR_SCANNER) }
                            )
                            .testTag("home_nav_scan")
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.20f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = { onNavigateScreen(AppScreen.COMPLAINTS) }
                            )
                            .testTag("home_nav_complaints")
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .weight(0.21f)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = { onNavigateScreen(AppScreen.HISTORY) }
                            )
                            .testTag("home_nav_history")
                    )
                }
            }
        }
    }
}
