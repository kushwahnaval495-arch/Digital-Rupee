package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.TransactionKind
import com.example.model.WalletTransaction
import com.example.ui.components.WalletGradientHeader
import com.example.ui.theme.AlertRed
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import java.util.Locale

@Composable
fun TransactionDetailsScreen(
    transaction: WalletTransaction,
    onBack: () -> Unit,
    onHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val status = if (transaction.isFailed) "Transaction Failed" else "Transaction Successful"
    val defaultNote = when (transaction.kind) {
        TransactionKind.TOP_UP_SUCCESS, TransactionKind.TOP_UP_FAILED -> "TOP-UP"
        TransactionKind.WITHDRAW -> "REDEEM"
        TransactionKind.RECEIVED -> "RECEIVED"
        else -> "PAY"
    }
    val note = transaction.note.ifBlank { defaultNote }
    val recipientHeading = if (transaction.isCredit) {
        "From : ${transaction.counterparty}"
    } else {
        "To : ${transaction.counterparty}"
    }
    val payeeAddress = transaction.payeeAddress.ifBlank {
        val slug = transaction.counterparty
            .lowercase(Locale.ENGLISH)
            .replace(Regex("[^a-z0-9]"), "")
            .take(18)
            .ifBlank { "walletuser" }
        "$slug@demo.wallet"
    }
    val initials = transaction.counterparty
        .split(Regex("\\s+"))
        .filter { it.isNotBlank() && it.lowercase(Locale.ENGLISH) !in setOf("mr", "mr.", "mrs", "mrs.") }
        .let { words ->
            if (words.isEmpty()) {
                "??"
            } else {
                "${words.first().first()}${words.last().first()}".uppercase(Locale.ENGLISH)
            }
        }
    val receiptText = buildString {
        appendLine("Digital Rupee transaction receipt")
        appendLine(recipientHeading)
        appendLine("Amount: e₹ ${"%.2f".format(Locale.ENGLISH, transaction.amount)}")
        appendLine("Status: $status")
        appendLine("Date: ${transaction.dateTime}")
        appendLine("Transaction ID: ${transaction.referenceId}")
        appendLine("Payee Address: $payeeAddress")
        append("Transaction Note: $note")
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBFD))
            .testTag("transaction_details_screen")
    ) {
        val flexibleGap = (maxHeight - 730.dp).coerceAtLeast(24.dp)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
        ) {
            WalletGradientHeader(
                modifier = Modifier.height(96.dp),
                roundedBottom = true
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp)
                        .height(52.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .testTag("transaction_details_back_button")
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back to transaction history",
                                tint = SurfaceWhite
                            )
                        }
                        Text(
                            text = "Back",
                            color = SurfaceWhite,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    IconButton(onClick = onHome) {
                        Icon(
                            imageVector = Icons.Outlined.Home,
                            contentDescription = "Home",
                            tint = SurfaceWhite
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .padding(horizontal = 24.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .size(88.dp)
                        .align(Alignment.TopCenter)
                        .offset(y = (-38).dp),
                    shape = CircleShape,
                    color = Color(0xFFF7E5FF),
                    shadowElevation = 3.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = initials,
                            color = BrandPurple,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 28.sp
                        )
                    }
                }
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFF7E5FF),
                    modifier = Modifier
                        .size(48.dp)
                        .align(Alignment.CenterEnd)
                ) {
                    IconButton(
                        onClick = {
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, receiptText)
                            }
                            context.startActivity(
                                Intent.createChooser(sendIntent, "Share transaction receipt")
                            )
                        },
                        modifier = Modifier.testTag("receipt_share_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Share,
                            contentDescription = "Share transaction receipt",
                            tint = Color(0xFFB521DB),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 30.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = recipientHeading,
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = TextPrimary,
                        fontWeight = FontWeight.Medium,
                        fontSize = 20.sp
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "e₹ ${"%.2f".format(Locale.ENGLISH, transaction.amount)}",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 32.sp
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (transaction.isFailed) {
                            Icons.Rounded.Cancel
                        } else {
                            Icons.Rounded.CheckCircle
                        },
                        contentDescription = null,
                        tint = if (transaction.isFailed) AlertRed else Color(0xFF00B83E),
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (transaction.isFailed) "Failed" else "Completed",
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = Color.Black,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = transaction.dateTime,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = Color.Black,
                        fontSize = 16.sp
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(18.dp))
                HorizontalDivider(color = Color(0xFFBDB6C0), thickness = 1.dp)

                Spacer(modifier = Modifier.height(flexibleGap))
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("transaction_receipt_card"),
                    shape = RoundedCornerShape(24.dp),
                    color = SurfaceWhite,
                    shadowElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                ReceiptLabel("Transaction ID")
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = transaction.referenceId,
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        color = Color(0xFF6B6572),
                                        fontSize = 16.sp,
                                        lineHeight = 22.sp
                                    ),
                                    modifier = Modifier.testTag("receipt_transaction_id")
                                )
                            }
                            IconButton(
                                onClick = { copyTransactionId(context, transaction.referenceId) },
                                modifier = Modifier
                                    .size(44.dp)
                                    .testTag("receipt_copy_id_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ContentCopy,
                                    contentDescription = "Copy Transaction ID",
                                    tint = BrandPurple,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }

                        ReceiptDivider()
                        ReceiptDetailSection(label = "Payee Address", value = payeeAddress)
                        ReceiptDivider()
                        ReceiptDetailSection(
                            label = "Status",
                            value = status,
                            valueColor = if (transaction.isFailed) AlertRed else Color(0xFF6B6572)
                        )
                        ReceiptDivider()
                        ReceiptDetailSection(
                            label = "Transaction Note",
                            value = note,
                            valueColor = TextPrimary
                        )
                        ReceiptDivider()
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(18.dp)
                            ) {
                                Image(
                                    painter = painterResource(R.drawable.receipt_sbi_logo),
                                    contentDescription = "SBI",
                                    modifier = Modifier.size(width = 76.dp, height = 34.dp)
                                )
                                Image(
                                    painter = painterResource(R.drawable.receipt_rbi_logo),
                                    contentDescription = "Reserve Bank of India",
                                    modifier = Modifier.size(width = 126.dp, height = 34.dp)
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(28.dp))
            }
        }
    }
}

private fun copyTransactionId(context: Context, transactionId: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText("Transaction ID", transactionId))
    Toast.makeText(context, "Transaction ID copied", Toast.LENGTH_SHORT).show()
}

@Composable
private fun ReceiptLabel(label: String) {
    Text(
        text = label,
        style = MaterialTheme.typography.titleSmall.copy(
            color = TextPrimary,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )
    )
}

@Composable
private fun ReceiptDetailSection(
    label: String,
    value: String,
    valueColor: Color = Color(0xFF6B6572)
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        ReceiptLabel(label)
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(
                color = valueColor,
                fontSize = 16.sp,
                lineHeight = 22.sp
            )
        )
    }
}

@Composable
private fun ReceiptDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 10.dp),
        color = Color(0xFFBCB6C1),
        thickness = 1.dp
    )
}
