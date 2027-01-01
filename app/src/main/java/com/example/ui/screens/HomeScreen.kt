package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.CurrencyExchange
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.PowerSettingsNew
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.AppScreen
import com.example.model.ContactPerson
import com.example.model.MerchantItem
import com.example.model.WalletUiState
import com.example.model.formatIndianAmount
import com.example.ui.components.DigitalRupeeEmblem
import com.example.ui.theme.AvatarPlum
import com.example.ui.theme.SurfaceSubtle
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.SwitchCoral
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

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
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .verticalScroll(rememberScrollState())
            .testTag("home_screen")
    ) {
        HomeHero(
            uiState = uiState,
            onProfileClick = onProfileClick,
            onLockClick = onLockClick,
            onToggleBalance = onToggleBalance,
            onMyQrClick = onMyQrClick,
            onSendClick = onSendClick,
            onAddBalanceClick = onAddBalanceClick,
            onWithdrawClick = onWithdrawClick
        )

        PartnerStrip()
        Spacer(Modifier.height(5.dp))
        PromoBanner(onClick = { onPromoCtaClick(0) })
        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(4) { index ->
                Box(
                    modifier = Modifier
                        .padding(horizontal = 3.dp)
                        .size(7.dp)
                        .clip(CircleShape)
                        .background(if (index == 0) AvatarPlum else Color(0xFFB7B7BE))
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        AutoLoadCard(
            enabled = uiState.autoLoadEnabled,
            onToggle = { onAutoLoadToggle(!uiState.autoLoadEnabled) }
        )
        Spacer(Modifier.height(14.dp))
        SectionTitle("People")
        Spacer(Modifier.height(6.dp))
        uiState.people.firstOrNull()?.let { person ->
            PersonCard(person = person, onClick = { onPersonClick(person) })
        }
        Spacer(Modifier.height(12.dp))
        SectionTitle("Merchant")
        Spacer(Modifier.height(6.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            uiState.merchants.forEach { merchant ->
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onMerchantClick(merchant) },
                    shape = RoundedCornerShape(14.dp),
                    color = SurfaceWhite,
                    shadowElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(SurfaceSubtle),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = merchant.initials,
                                color = AvatarPlum,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = merchant.name,
                            color = TextPrimary,
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(104.dp))
    }
}

@Composable
private fun HomeHero(
    uiState: WalletUiState,
    onProfileClick: () -> Unit,
    onLockClick: () -> Unit,
    onToggleBalance: () -> Unit,
    onMyQrClick: () -> Unit,
    onSendClick: () -> Unit,
    onAddBalanceClick: () -> Unit,
    onWithdrawClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(Color(0xFF561183), Color(0xFF351586), Color(0xFF121D91))
                )
            )
            .statusBarsPadding()
            .padding(bottom = 12.dp)
    ) {
        Box {
            DigitalRupeeEmblem(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 16.dp, top = 72.dp),
                size = 148.dp,
                ringColor = SurfaceWhite.copy(alpha = 0.075f),
                symbolColor = SurfaceWhite.copy(alpha = 0.075f)
            )
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 14.dp, end = 12.dp, top = 6.dp, bottom = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HeaderCircleButton(
                        icon = Icons.Outlined.PersonOutline,
                        description = "Profile",
                        onClick = onProfileClick,
                        tag = "home_profile_avatar",
                        profileStyle = true
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 8.dp)
                            .clipToBounds(),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = "Welcome ${uiState.profile.fullName}",
                            color = SurfaceWhite,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier
                                .fillMaxWidth()
                                .basicMarquee(
                                    iterations = Int.MAX_VALUE,
                                    initialDelayMillis = 700,
                                    repeatDelayMillis = 0
                                )
                                .testTag("home_welcome_marquee")
                        )
                    }
                    HeaderCircleButton(
                        icon = Icons.Outlined.PowerSettingsNew,
                        description = "Lock wallet",
                        onClick = onLockClick,
                        tag = "home_lock_button"
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(72.dp)
                            .clickable(onClick = onToggleBalance)
                            .testTag("home_wallet_balance_toggle"),
                        shape = RoundedCornerShape(14.dp),
                        color = SurfaceWhite.copy(alpha = 0.12f)
                    ) {
                        Box(Modifier.fillMaxSize().padding(10.dp)) {
                            Text(
                                text = "My Wallet",
                                color = SurfaceWhite,
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                ),
                                modifier = Modifier.align(Alignment.TopStart)
                            )
                            Icon(
                                imageVector = if (uiState.isBalanceVisible) {
                                    Icons.Rounded.Visibility
                                } else {
                                    Icons.Outlined.VisibilityOff
                                },
                                contentDescription = if (uiState.isBalanceVisible) "Hide balance" else "Show balance",
                                tint = SurfaceWhite,
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .size(18.dp)
                            )
                            Row(
                                modifier = Modifier.align(Alignment.BottomStart),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.AccountBalanceWallet,
                                    contentDescription = null,
                                    tint = SurfaceWhite.copy(alpha = 0.9f),
                                    modifier = Modifier.size(18.dp)
                                )
                                if (uiState.isBalanceVisible) {
                                    Text(
                                        text = "e₹ ${formatIndianAmount(uiState.balance)}",
                                        color = SurfaceWhite,
                                        style = MaterialTheme.typography.labelMedium,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(72.dp)
                            .clickable(onClick = onMyQrClick)
                            .testTag("home_my_qr_button"),
                        shape = RoundedCornerShape(14.dp),
                        color = SurfaceWhite.copy(alpha = 0.12f)
                    ) {
                        Box(Modifier.fillMaxSize().padding(9.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(RoundedCornerShape(11.dp))
                                    .background(SurfaceWhite.copy(alpha = 0.34f)),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.QrCode2,
                                    contentDescription = null,
                                    tint = SurfaceWhite,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "My QR",
                                    color = SurfaceWhite,
                                    style = MaterialTheme.typography.titleSmall.copy(fontSize = 13.sp)
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 18.dp, end = 14.dp, top = 12.dp, bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = null,
                        tint = SurfaceWhite,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = "Please do not use Credit Card to load CBDC Wallet",
                        color = SurfaceWhite,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    HeroAction(
                        label = "Send",
                        icon = Icons.Outlined.CurrencyExchange,
                        onClick = onSendClick,
                        tag = "home_send_button",
                        rupeeArrow = true
                    )
                    HeroAction(
                        label = "Add Balance",
                        icon = Icons.Outlined.AccountBalanceWallet,
                        onClick = onAddBalanceClick,
                        tag = "home_add_balance_button"
                    )
                    HeroAction(
                        label = "Withdraw",
                        icon = Icons.Outlined.Payments,
                        onClick = onWithdrawClick,
                        tag = "home_withdraw_button"
                    )
                }
            }
        }
    }
}

@Composable
private fun HeaderCircleButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    description: String,
    onClick: () -> Unit,
    tag: String,
    profileStyle: Boolean = false
) {
    Box(
        modifier = Modifier
            .size(if (profileStyle) 36.dp else 34.dp)
            .clip(CircleShape)
            .background(if (profileStyle) Color(0xFFF3F0E6) else Color.Transparent)
            .clickable(onClick = onClick)
            .testTag(tag),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = description,
            tint = if (profileStyle) TextPrimary else SurfaceWhite,
            modifier = Modifier.size(if (profileStyle) 20.dp else 21.dp)
        )
    }
}

@Composable
private fun HeroAction(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    tag: String,
    rupeeArrow: Boolean = false
) {
    Column(
        modifier = Modifier
            .width(92.dp)
            .clickable(onClick = onClick)
            .testTag(tag),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(CircleShape)
                .background(SurfaceWhite.copy(alpha = 0.48f)),
            contentAlignment = Alignment.Center
        ) {
            if (rupeeArrow) {
                SendRupeeIcon()
            } else {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = SurfaceWhite,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
        Spacer(Modifier.height(5.dp))
        Text(
            text = label,
            color = SurfaceWhite,
            style = MaterialTheme.typography.labelMedium.copy(
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium
            ),
            maxLines = 1
        )
    }
}

@Composable
private fun BoxScope.SendRupeeIcon() {
    androidx.compose.foundation.Canvas(
        modifier = Modifier
            .align(Alignment.Center)
            .size(27.dp)
    ) {
        val stroke = 2.dp.toPx()
        val inset = stroke
        val arcSize = Size(size.width - inset * 2, size.height - inset * 2)
        drawArc(
            color = SurfaceWhite,
            startAngle = 42f,
            sweepAngle = 278f,
            useCenter = false,
            topLeft = Offset(inset, inset),
            size = arcSize,
            style = Stroke(width = stroke, cap = StrokeCap.Round)
        )
        val arrowStart = Offset(size.width * 0.67f, size.height * 0.10f)
        val arrowCorner = Offset(size.width * 0.91f, size.height * 0.10f)
        val arrowEnd = Offset(size.width * 0.91f, size.height * 0.34f)
        drawLine(SurfaceWhite, arrowStart, arrowCorner, stroke, StrokeCap.Round)
        drawLine(SurfaceWhite, arrowCorner, arrowEnd, stroke, StrokeCap.Round)
    }
    Text(
        text = "₹",
        color = SurfaceWhite,
        fontSize = 17.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.align(Alignment.Center)
    )
}

@Composable
private fun PartnerStrip() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(66.dp)
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(R.drawable.receipt_sbi_logo),
            contentDescription = "SBI demo partner",
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(width = 68.dp, height = 30.dp)
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            DigitalRupeeEmblem(size = 30.dp)
            Text(
                text = "Cash, but Digital!",
                color = TextSecondary,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 7.sp,
                    fontWeight = FontWeight.SemiBold
                )
            )
        }
        Image(
            painter = painterResource(R.drawable.receipt_rbi_logo),
            contentDescription = "RBI reference mark",
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(width = 82.dp, height = 28.dp)
        )
    }
}

@Composable
private fun PromoBanner(onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
            .height(96.dp)
            .clickable(onClick = onClick)
            .testTag("home_promo_banner"),
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFF4A087F)
    ) {
        Box(Modifier.fillMaxSize()) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp, top = 10.dp, bottom = 10.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Congratulations!",
                    color = SurfaceWhite,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                )
                Text(
                    text = "Now, you can easily send\ntokens without a CBDC PIN",
                    color = SurfaceWhite,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                    lineHeight = 14.sp
                )
                Spacer(Modifier.height(5.dp))
                Text(
                    text = "Enable now  ›",
                    color = Color(0xFF4A087F),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp
                    ),
                    modifier = Modifier
                        .clip(RoundedCornerShape(50.dp))
                        .background(SurfaceWhite)
                        .padding(horizontal = 9.dp, vertical = 4.dp)
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(0.7f)
                    .clip(RoundedCornerShape(topStart = 80.dp, bottomStart = 80.dp))
                    .background(SurfaceWhite),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = R.drawable.img_wallet_promo_1798570636768,
                    contentDescription = "Wallet and digital coin illustration",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(6.dp)
                )
            }
          }
          Text(
              text = "New",
              color = Color(0xFF4A087F),
              style = MaterialTheme.typography.labelSmall.copy(
                  fontWeight = FontWeight.Bold,
                  fontSize = 8.sp
              ),
              modifier = Modifier
                  .align(Alignment.TopStart)
                  .offset(x = (-12).dp, y = 8.dp)
                  .rotate(-35f)
                  .background(Color(0xFFFFE56A))
                  .padding(horizontal = 17.dp, vertical = 3.dp)
          )
        }
    }
}

@Composable
private fun AutoLoadCard(enabled: Boolean, onToggle: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
            .clickable(onClick = onToggle)
            .testTag("home_auto_load_toggle"),
        shape = RoundedCornerShape(12.dp),
        color = SurfaceWhite,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Auto Load Wallet",
                    color = Color(0xFFD05A59),
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "Automatically load your wallet while transacting",
                    color = Color(0xFFC98280),
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 9.sp),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .size(width = 40.dp, height = 22.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(if (enabled) SwitchCoral.copy(alpha = 0.32f) else Color(0xFFE0E0E5))
                    .padding(3.dp),
                contentAlignment = if (enabled) Alignment.CenterEnd else Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(if (enabled) SwitchCoral else Color(0xFF8A8991))
                )
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        color = TextPrimary,
        style = MaterialTheme.typography.titleSmall.copy(
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        ),
        modifier = Modifier.padding(horizontal = 16.dp)
    )
}

@Composable
private fun PersonCard(person: ContactPerson, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable(onClick = onClick)
            .testTag("home_person_first"),
        shape = RoundedCornerShape(12.dp),
        color = SurfaceWhite,
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(start = 12.dp, top = 10.dp, bottom = 10.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(AvatarPlum),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = person.initials,
                    color = SurfaceWhite,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = person.displayName,
                color = TextPrimary,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                lineHeight = 12.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
