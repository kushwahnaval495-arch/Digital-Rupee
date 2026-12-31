package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBackIos
import androidx.compose.material.icons.rounded.FlashOff
import androidx.compose.material.icons.rounded.FlashOn
import androidx.compose.material.icons.rounded.QrCode2
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.MerchantItem
import com.example.ui.theme.BrandIndigo
import com.example.ui.theme.BrandMagenta
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.RupeeEmerald
import com.example.ui.theme.SurfaceWhite

@Composable
fun ScannerScreen(
    merchants: List<MerchantItem>,
    onBack: () -> Unit,
    onShowMyQr: () -> Unit,
    onQuickPayMerchant: (MerchantItem) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    var torchOn by remember { mutableStateOf(false) }

    val transition = rememberInfiniteTransition(label = "scan_line")
    val beamProgress by transition.animateFloat(
        initialValue = 0.08f,
        targetValue = 0.92f,
        animationSpec = infiniteRepeatable(
            animation = tween(1900, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "beam_y"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF141126), Color(0xFF20183D), Color(0xFF12101F))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(onClick = onBack)
                        .height(48.dp)
                        .padding(horizontal = 6.dp)
                        .testTag("scanner_back_button"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBackIos,
                        contentDescription = "Back",
                        tint = SurfaceWhite,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Back",
                        style = MaterialTheme.typography.titleMedium.copy(color = SurfaceWhite)
                    )
                }

                IconButton(
                    onClick = { torchOn = !torchOn },
                    modifier = Modifier.testTag("scanner_torch_toggle")
                ) {
                    Icon(
                        imageVector = if (torchOn) Icons.Rounded.FlashOn else Icons.Rounded.FlashOff,
                        contentDescription = "Toggle Torch",
                        tint = if (torchOn) Color(0xFFFFD54F) else SurfaceWhite
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Scan Any Digital Rupee QR",
                style = MaterialTheme.typography.headlineSmall.copy(
                    color = SurfaceWhite,
                    fontWeight = FontWeight.Bold
                ),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Demo Scanner Preview • Tap a merchant below to simulate",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = SurfaceWhite.copy(alpha = 0.72f)
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.weight(1f))

            // Animated QR Frame
            Box(
                modifier = Modifier.size(256.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val corner = 38.dp.toPx()
                    val stroke = 5.dp.toPx()
                    val w = size.width
                    val h = size.height
                    val c = Color(0xFF4ADE80)

                    // Top-left
                    drawLine(c, Offset(0f, 0f), Offset(corner, 0f), stroke, StrokeCap.Round)
                    drawLine(c, Offset(0f, 0f), Offset(0f, corner), stroke, StrokeCap.Round)
                    // Top-right
                    drawLine(c, Offset(w, 0f), Offset(w - corner, 0f), stroke, StrokeCap.Round)
                    drawLine(c, Offset(w, 0f), Offset(w, corner), stroke, StrokeCap.Round)
                    // Bottom-left
                    drawLine(c, Offset(0f, h), Offset(corner, h), stroke, StrokeCap.Round)
                    drawLine(c, Offset(0f, h), Offset(0f, h - corner), stroke, StrokeCap.Round)
                    // Bottom-right
                    drawLine(c, Offset(w, h), Offset(w - corner, h), stroke, StrokeCap.Round)
                    drawLine(c, Offset(w, h), Offset(w, h - corner), stroke, StrokeCap.Round)

                    // Moving laser beam
                    val y = h * beamProgress
                    drawLine(
                        brush = Brush.horizontalGradient(
                            listOf(Color.Transparent, BrandMagenta, RupeeEmerald, Color.Transparent)
                        ),
                        start = Offset(12f, y),
                        end = Offset(w - 12f, y),
                        strokeWidth = 4.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }

                Icon(
                    imageVector = Icons.Rounded.QrCode2,
                    contentDescription = null,
                    tint = SurfaceWhite.copy(alpha = 0.16f),
                    modifier = Modifier.size(130.dp)
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Quick demo merchant pay tray
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(22.dp),
                color = SurfaceWhite.copy(alpha = 0.10f)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Quick Pay Demo Merchants",
                        style = MaterialTheme.typography.titleSmall.copy(
                            color = SurfaceWhite,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        merchants.take(3).forEach { merchant ->
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(SurfaceWhite.copy(alpha = 0.12f))
                                    .clickable { onQuickPayMerchant(merchant) }
                                    .padding(vertical = 10.dp, horizontal = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(Brush.linearGradient(listOf(BrandIndigo, BrandPurple))),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = merchant.initials,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = SurfaceWhite,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = merchant.name.split(" ").first(),
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = SurfaceWhite
                                    ),
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Surface(
                modifier = Modifier
                    .clip(RoundedCornerShape(50.dp))
                    .clickable(onClick = onShowMyQr)
                    .height(48.dp)
                    .testTag("scanner_show_my_qr"),
                shape = RoundedCornerShape(50.dp),
                color = SurfaceWhite
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.QrCode2,
                        contentDescription = null,
                        tint = BrandPurple,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Show My QR",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = BrandPurple,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
