package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.model.AppScreen
import com.example.ui.theme.BrandDeepNavy
import com.example.ui.theme.BrandIndigo
import com.example.ui.theme.BrandMagenta
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandRoyalBlue
import com.example.ui.theme.RupeeEmerald
import com.example.ui.theme.RupeeNavy
import com.example.ui.theme.SkyWaveLight
import com.example.ui.theme.SkyWaveTop
import com.example.ui.theme.SurfaceSubtle
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlin.math.abs

/**
 * Original geometric eRupee emblem (distinct from official bank trademarks).
 */
@Composable
fun DigitalRupeeEmblem(
    modifier: Modifier = Modifier,
    size: Dp = 72.dp,
    ringColor: Color = RupeeEmerald,
    symbolColor: Color = RupeeNavy,
    showTagline: Boolean = false
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.size(size),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val strokeWidth = this.size.minDimension * 0.145f
                val inset = strokeWidth / 2f + this.size.minDimension * 0.03f
                val arcSize = Size(this.size.width - inset * 2f, this.size.height - inset * 2f)
                // Bold green stylized 'e' outer ring arc
                drawArc(
                    color = ringColor,
                    startAngle = 15f,
                    sweepAngle = 330f,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
                )
                // Horizontal bar completing the stylized 'e'
                val midY = this.size.height * 0.435f
                drawLine(
                    color = ringColor,
                    start = Offset(this.size.width * 0.49f, midY),
                    end = Offset(this.size.width - inset + strokeWidth * 0.12f, midY),
                    strokeWidth = strokeWidth * 0.72f,
                    cap = StrokeCap.Butt
                )
                // Bold deep navy rupee symbol centered inside
                val w = this.size.width
                val h = this.size.height
                val rsStroke = w * 0.095f
                val topBarY = h * 0.28f
                val midBarY = h * 0.415f
                val leftX = w * 0.30f
                val rightX = w * 0.62f

                drawLine(
                    color = symbolColor,
                    start = Offset(leftX, topBarY),
                    end = Offset(rightX, topBarY),
                    strokeWidth = rsStroke,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = symbolColor,
                    start = Offset(leftX, midBarY),
                    end = Offset(rightX * 0.96f, midBarY),
                    strokeWidth = rsStroke,
                    cap = StrokeCap.Round
                )
                val curve = Path().apply {
                    moveTo(leftX + w * 0.03f, topBarY)
                    cubicTo(
                        w * 0.59f, topBarY,
                        w * 0.59f, h * 0.57f,
                        leftX, h * 0.57f
                    )
                    lineTo(w * 0.54f, h * 0.80f)
                }
                drawPath(
                    path = curve,
                    color = symbolColor,
                    style = Stroke(width = rsStroke, cap = StrokeCap.Round)
                )
            }
        }
        if (showTagline) {
            Spacer(modifier = Modifier.height(6.dp))
            Row {
                Text(
                    text = "Cash, but ",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0B6D38)
                    )
                )
                Text(
                    text = "Digital !",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.Bold,
                        color = RupeeEmerald
                    )
                )
            }
        }
    }
}

/**
 * Compact custom partner badge replacing official bank trademarks.
 */
@Composable
fun OriginalBankBadge(
    label: String = "ePay Demo",
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Box(
            modifier = Modifier
                .size(if (compact) 18.dp else 24.dp)
                .clip(CircleShape)
                .background(
                    Brush.linearGradient(listOf(BrandIndigo, BrandMagenta))
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.AccountBalance,
                contentDescription = null,
                tint = SurfaceWhite,
                modifier = Modifier.size(if (compact) 11.dp else 14.dp)
            )
        }
        Text(
            text = label,
            style = if (compact) {
                MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
            } else {
                MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            },
            color = BrandIndigo
        )
    }
}

/**
 * Reusable royal purple gradient header with oversized subtle rupee watermark.
 */
@Composable
fun WalletGradientHeader(
    modifier: Modifier = Modifier,
    roundedBottom: Boolean = true,
    content: @Composable () -> Unit
) {
    val shape = if (roundedBottom) {
        RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)
    } else {
        RoundedCornerShape(0.dp)
    }
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        BrandMagenta.copy(alpha = 0.92f),
                        BrandPurple,
                        BrandIndigo,
                        BrandRoyalBlue
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(1050f, 900f)
                )
            )
    ) {
        // Subtle translucent eRupee watermark in upper right
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 32.dp, y = 14.dp)
        ) {
            DigitalRupeeEmblem(
                size = 154.dp,
                ringColor = SurfaceWhite.copy(alpha = 0.09f),
                symbolColor = SurfaceWhite.copy(alpha = 0.09f)
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
        ) {
            content()
        }
    }
}

/**
 * Programmatic deterministic QR-style preview card with eRupee center mark.
 */
@Composable
fun WalletQrCodeCard(
    seedText: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        shape = RoundedCornerShape(18.dp),
        color = SurfaceWhite,
        border = BorderStroke(1.2.dp, BrandPurple.copy(alpha = 0.25f)),
        shadowElevation = 2.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            // Top & bottom captions
            Text(
                text = "Digital Rupee Demo Wallet",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                ),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 0.dp)
            )
            Text(
                text = "Digital Rupee Demo Wallet",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                ),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 0.dp)
            )
            // Side rotated captions
            Text(
                text = "Demo QR Preview",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 9.5.sp,
                    color = TextSecondary
                ),
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .rotate(-90f)
                    .offset(y = (-24).dp)
            )
            Text(
                text = "Demo QR Preview",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 9.5.sp,
                    color = TextSecondary
                ),
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .rotate(90f)
                    .offset(y = (-24).dp)
            )

            // Main rounded blue-bordered QR matrix
            Box(
                modifier = Modifier
                    .padding(vertical = 22.dp, horizontal = 24.dp)
                    .size(204.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(3.dp, Color(0xFF1D56B3), RoundedCornerShape(16.dp))
                    .background(SurfaceWhite)
                    .padding(10.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .semantics { contentDescription = "Wallet Demo QR Code" }
                ) {
                    val grid = 25
                    val cell = size.width / grid
                    val dotColor = Color(0xFF2855A3)
                    val hashSeed = seedText.hashCode()

                    fun drawFinder(row: Int, col: Int) {
                        val ox = col * cell
                        val oy = row * cell
                        drawRoundRect(
                            color = dotColor,
                            topLeft = Offset(ox, oy),
                            size = Size(cell * 7, cell * 7),
                            cornerRadius = CornerRadius(cell * 1.1f, cell * 1.1f)
                        )
                        drawRoundRect(
                            color = Color.White,
                            topLeft = Offset(ox + cell, oy + cell),
                            size = Size(cell * 5, cell * 5),
                            cornerRadius = CornerRadius(cell * 0.6f, cell * 0.6f)
                        )
                        drawRoundRect(
                            color = dotColor,
                            topLeft = Offset(ox + cell * 2, oy + cell * 2),
                            size = Size(cell * 3, cell * 3),
                            cornerRadius = CornerRadius(cell * 0.4f, cell * 0.4f)
                        )
                    }

                    for (r in 0 until grid) {
                        for (c in 0 until grid) {
                            val inTopLeft = r < 8 && c < 8
                            val inTopRight = r < 8 && c >= grid - 8
                            val inBottomLeft = r >= grid - 8 && c < 8
                            if (inTopLeft || inTopRight || inBottomLeft) continue

                            val v = abs((r * 73856093 xor c * 19349663 xor hashSeed) % 100)
                            if (v < 52) {
                                drawRoundRect(
                                    color = dotColor,
                                    topLeft = Offset(c * cell + cell * 0.1f, r * cell + cell * 0.1f),
                                    size = Size(cell * 0.8f, cell * 0.8f),
                                    cornerRadius = CornerRadius(cell * 0.2f, cell * 0.2f)
                                )
                            }
                        }
                    }
                    drawFinder(0, 0)
                    drawFinder(0, grid - 7)
                    drawFinder(grid - 7, 0)
                }

                // Translucent center eRupee emblem overlay
                Box(
                    modifier = Modifier
                        .size(106.dp)
                        .clip(CircleShape)
                        .background(SurfaceWhite.copy(alpha = 0.68f)),
                    contentAlignment = Alignment.Center
                ) {
                    DigitalRupeeEmblem(
                        size = 94.dp,
                        ringColor = RupeeEmerald.copy(alpha = 0.72f),
                        symbolColor = RupeeNavy.copy(alpha = 0.78f)
                    )
                }
            }
        }
    }
}

/**
 * Persistent bottom navigation bar with center floating circular QR Scan button.
 */
@Composable
fun WalletBottomNavBar(
    currentScreen: AppScreen,
    onSelectScreen: (AppScreen) -> Unit,
    onScanClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
        ) {
            // Subtle curved cradle background dipping smoothly under center QR FAB
            Canvas(
                modifier = Modifier.matchParentSize()
            ) {
                val w = size.width
                val h = size.height
                val centerX = w / 2f
                val notchWidth = 38.dp.toPx()
                val notchDepth = 15.dp.toPx()
                val navPath = Path().apply {
                    moveTo(0f, 10.dp.toPx())
                    quadraticTo(0f, 0f, 14.dp.toPx(), 0f)
                    lineTo(centerX - notchWidth, 0f)
                    cubicTo(
                        centerX - notchWidth * 0.58f, 0f,
                        centerX - notchWidth * 0.55f, notchDepth,
                        centerX, notchDepth
                    )
                    cubicTo(
                        centerX + notchWidth * 0.55f, notchDepth,
                        centerX + notchWidth * 0.58f, 0f,
                        centerX + notchWidth, 0f
                    )
                    lineTo(w - 14.dp.toPx(), 0f)
                    quadraticTo(w, 0f, w, 10.dp.toPx())
                    lineTo(w, h)
                    lineTo(0f, h)
                    close()
                }
                drawPath(path = navPath, color = SurfaceWhite)
                drawPath(
                    path = navPath,
                    color = Color(0xFFE6E4EE),
                    style = Stroke(width = 1.dp.toPx())
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .height(60.dp)
                    .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomNavItem(
                    label = "Home",
                    selected = currentScreen == AppScreen.HOME,
                    selectedIcon = Icons.Rounded.Home,
                    unselectedIcon = Icons.Outlined.Home,
                    tag = "nav_home",
                    onClick = { onSelectScreen(AppScreen.HOME) }
                )
                BottomNavItem(
                    label = "Support",
                    selected = currentScreen == AppScreen.SUPPORT,
                    selectedIcon = Icons.Rounded.SupportAgent,
                    unselectedIcon = Icons.Outlined.SupportAgent,
                    tag = "nav_support",
                    onClick = { onSelectScreen(AppScreen.SUPPORT) }
                )
                Spacer(modifier = Modifier.width(52.dp))
                BottomNavItem(
                    label = "Complaints",
                    selected = currentScreen == AppScreen.COMPLAINTS,
                    selectedIcon = Icons.Rounded.Description,
                    unselectedIcon = Icons.Outlined.Description,
                    tag = "nav_complaints",
                    onClick = { onSelectScreen(AppScreen.COMPLAINTS) }
                )
                BottomNavItem(
                    label = "History",
                    selected = currentScreen == AppScreen.HISTORY,
                    selectedIcon = Icons.Rounded.History,
                    unselectedIcon = Icons.Outlined.History,
                    tag = "nav_history",
                    onClick = { onSelectScreen(AppScreen.HISTORY) }
                )
            }
        }

        // Elevated center circular QR Scanner button
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-16).dp)
                .size(44.dp)
                .clip(CircleShape)
                .background(
                    Brush.verticalGradient(
                        listOf(BrandIndigo, BrandPurple, BrandMagenta)
                    )
                )
                .clickable(onClick = onScanClick)
                .testTag("fab_scan_qr"),
            contentAlignment = Alignment.Center
        ) {
            ScanBracketMark(
                modifier = Modifier.size(20.dp),
                tint = SurfaceWhite
            )
        }
    }
}

@Composable
private fun ScanBracketMark(
    modifier: Modifier = Modifier,
    tint: Color
) {
    Canvas(modifier = modifier) {
        val strokeWidth = 1.8.dp.toPx()
        val inset = size.minDimension * 0.16f
        val edge = size.minDimension * 0.28f
        val right = size.width - inset
        val bottom = size.height - inset

        drawLine(tint, Offset(inset, inset), Offset(inset + edge, inset), strokeWidth, StrokeCap.Round)
        drawLine(tint, Offset(inset, inset), Offset(inset, inset + edge), strokeWidth, StrokeCap.Round)
        drawLine(tint, Offset(right - edge, inset), Offset(right, inset), strokeWidth, StrokeCap.Round)
        drawLine(tint, Offset(right, inset), Offset(right, inset + edge), strokeWidth, StrokeCap.Round)
        drawLine(tint, Offset(inset, bottom - edge), Offset(inset, bottom), strokeWidth, StrokeCap.Round)
        drawLine(tint, Offset(inset, bottom), Offset(inset + edge, bottom), strokeWidth, StrokeCap.Round)
        drawLine(tint, Offset(right - edge, bottom), Offset(right, bottom), strokeWidth, StrokeCap.Round)
        drawLine(tint, Offset(right, bottom - edge), Offset(right, bottom), strokeWidth, StrokeCap.Round)
        drawLine(
            tint,
            Offset(size.width * 0.39f, size.height * 0.5f),
            Offset(size.width * 0.61f, size.height * 0.5f),
            strokeWidth,
            StrokeCap.Round
        )
    }
}

@Composable
private fun BottomNavItem(
    label: String,
    selected: Boolean,
    selectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    unselectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    tag: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(if (selected) SurfaceSubtle else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 6.dp)
            .testTag(tag),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = if (selected) selectedIcon else unselectedIcon,
            contentDescription = label,
            tint = if (selected) BrandIndigo else TextSecondary,
            modifier = Modifier.size(19.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                fontSize = 10.sp,
                color = if (selected) BrandIndigo else TextSecondary
            ),
            maxLines = 1,
            softWrap = false
        )
    }
}

/**
 * Sky-blue wave modal dialog matching the "Please Wait..." screen from the attachments.
 */
@Composable
fun PleaseWaitDialog(
    message: String = "Please Wait…"
) {
    Dialog(
        onDismissRequest = { },
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.86f)
                .testTag("please_wait_dialog"),
            shape = RoundedCornerShape(28.dp),
            color = SurfaceWhite,
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val w = size.width
                        val h = size.height
                        val wavePath = Path().apply {
                            moveTo(0f, 0f)
                            lineTo(w, 0f)
                            lineTo(w, h * 0.78f)
                            cubicTo(
                                w * 0.75f, h * 0.62f,
                                w * 0.56f, h * 1.04f,
                                w * 0.30f, h * 0.84f
                            )
                            cubicTo(
                                w * 0.14f, h * 0.72f,
                                w * 0.05f, h * 0.80f,
                                0f, h * 0.86f
                            )
                            close()
                        }
                        drawPath(
                            path = wavePath,
                            brush = Brush.verticalGradient(
                                listOf(SkyWaveTop, SkyWaveLight)
                            )
                        )
                    }
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(bottom = 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(R.drawable.receipt_sbi_logo),
                            contentDescription = "Demo partner logo",
                            modifier = Modifier.size(width = 72.dp, height = 28.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        DigitalRupeeEmblem(size = 64.dp, showTagline = true)
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
                CircularProgressIndicator(
                    modifier = Modifier.size(52.dp),
                    color = TextPrimary,
                    trackColor = SurfaceSubtle,
                    strokeWidth = 3.5.dp
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = message,
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = TextSecondary,
                        fontWeight = FontWeight.Medium
                    ),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(18.dp))
                Image(
                    painter = painterResource(R.drawable.receipt_sbi_logo),
                    contentDescription = "Demo partner logo",
                    modifier = Modifier.size(width = 86.dp, height = 32.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                DemoPreviewChip(text = "SIMULATED • DEMO ONLY")
                Spacer(modifier = Modifier.height(22.dp))
            }
        }
    }
}

/**
 * Small subtle badge indicating sample demo data.
 */
@Composable
fun DemoPreviewChip(
    text: String = "Demo Preview • Sample Data",
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50.dp),
        color = SurfaceSubtle,
        border = BorderStroke(1.dp, BrandPurple.copy(alpha = 0.16f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(
                color = BrandPurple,
                fontWeight = FontWeight.SemiBold
            ),
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
        )
    }
}

/**
 * Fits a fixed-aspect-ratio screen layout completely inside the available space
 * without cropping, stretching, or overflowing on any mobile aspect ratio.
 */
@Composable
fun ResponsiveAspectBox(
    aspectRatio: Float,
    modifier: Modifier = Modifier,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    content: @Composable BoxScope.() -> Unit
) {
    val alignment = when (verticalAlignment) {
        Alignment.Top -> Alignment.TopCenter
        Alignment.Bottom -> Alignment.BottomCenter
        else -> Alignment.Center
    }
    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = alignment
    ) {
        val availableWidth = maxWidth
        val availableHeight = maxHeight
        val containerRatio = if (availableHeight > 0.dp) availableWidth / availableHeight else aspectRatio
        val fittedWidth: Dp
        val fittedHeight: Dp
        if (containerRatio > aspectRatio) {
            fittedHeight = availableHeight
            fittedWidth = availableHeight * aspectRatio
        } else {
            fittedWidth = availableWidth
            fittedHeight = availableWidth / aspectRatio
        }
        Box(
            modifier = Modifier.size(width = fittedWidth, height = fittedHeight),
            content = content
        )
    }
}
