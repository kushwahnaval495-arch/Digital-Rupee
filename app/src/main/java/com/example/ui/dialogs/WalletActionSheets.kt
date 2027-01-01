package com.example.ui.dialogs

import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.TransactionFilter
import com.example.model.TransactionKind
import com.example.model.WalletTransaction
import com.example.model.formatIndianAmount
import com.example.ui.components.DemoPreviewChip
import com.example.ui.components.OriginalBankBadge
import com.example.ui.theme.AlertRed
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.RupeeEmerald
import com.example.ui.theme.SurfaceSubtle
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

enum class ActiveSheet {
    NONE,
    SEND,
    ADD_BALANCE,
    WITHDRAW,
    FILTER_HISTORY,
    PIN_SETTINGS,
    COLLECT_RUPEE,
    AUTO_REDEEM,
    LANGUAGE,
    AADHAAR_WALLET,
    NEW_COMPLAINT
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SendMoneySheet(
    initialRecipient: String = "",
    onDismiss: () -> Unit,
    onConfirmSend: (
        recipient: String,
        payeeAddress: String,
        amount: Double,
        note: String,
        isUpi: Boolean
    ) -> Boolean
) {
    var recipient by remember { mutableStateOf(initialRecipient) }
    var payeeAddress by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("100") }
    var note by remember { mutableStateOf("PAY") }
    var isUpi by remember { mutableStateOf(true) }
    var validationMessage by remember { mutableStateOf<String?>(null) }

    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = SurfaceWhite) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Send Digital Rupee",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            )
            OutlinedTextField(
                value = recipient,
                onValueChange = { recipient = it },
                label = { Text("Receiver Name") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("send_recipient_input")
            )
            OutlinedTextField(
                value = payeeAddress,
                onValueChange = { payeeAddress = it },
                label = { Text("Payee Address") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("send_payee_address_input")
            )
            OutlinedTextField(
                value = amountText,
                onValueChange = { text ->
                    if (text.all { it.isDigit() || it == '.' }) amountText = text
                },
                label = { Text("Amount (e₹)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("send_amount_input")
            )
            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                label = { Text("Transaction Note") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("send_transaction_note_input")
            )
            validationMessage?.let { message ->
                Text(
                    text = message,
                    color = AlertRed,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                listOf("50", "100", "500", "1000").forEach { quick ->
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { amountText = quick }
                            .height(48.dp),
                        shape = RoundedCornerShape(10.dp),
                        color = if (amountText == quick) SurfaceSubtle else SurfaceWhite,
                        border = BorderStroke(
                            1.dp,
                            if (amountText == quick) BrandPurple else DividerSubtle
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "₹$quick",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    color = if (amountText == quick) BrandPurple else TextPrimary
                                )
                            )
                        }
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Mark as UPI payment", style = MaterialTheme.typography.bodyMedium)
                Switch(checked = isUpi, onCheckedChange = { isUpi = it })
            }
            Button(
                onClick = {
                    val amount = amountText.toDoubleOrNull()
                    validationMessage = when {
                        recipient.isBlank() -> "Enter the receiver name."
                        payeeAddress.isBlank() -> "Enter the payee address."
                        amount == null || amount <= 0.0 -> "Enter an amount greater than zero."
                        note.isBlank() -> "Enter a transaction note."
                        else -> null
                    }
                    if (validationMessage == null) {
                        amount?.let { validAmount ->
                            if (onConfirmSend(recipient, payeeAddress, validAmount, note, isUpi)) {
                                onDismiss()
                            }
                        }
                    }
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("confirm_send_button")
            ) {
                Text("Send Now (Demo)", fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddOrWithdrawSheet(
    title: String,
    ctaLabel: String,
    noteText: String,
    onDismiss: () -> Unit,
    onConfirm: (Double) -> Unit
) {
    var amountText by remember { mutableStateOf("500") }

    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = SurfaceWhite) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            )
            Text(
                text = noteText,
                style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
            )
            OutlinedTextField(
                value = amountText,
                onValueChange = { text ->
                    if (text.all { it.isDigit() || it == '.' }) amountText = text
                },
                label = { Text("Amount (e₹)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                listOf("500", "1000", "2000", "5000").forEach { quick ->
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { amountText = quick }
                            .height(48.dp),
                        shape = RoundedCornerShape(10.dp),
                        color = if (amountText == quick) SurfaceSubtle else SurfaceWhite,
                        border = BorderStroke(
                            1.dp,
                            if (amountText == quick) BrandPurple else DividerSubtle
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "₹$quick",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    color = if (amountText == quick) BrandPurple else TextPrimary
                                )
                            )
                        }
                    }
                }
            }
            Button(
                onClick = {
                    val amount = amountText.toDoubleOrNull()?.takeIf { it > 0 } ?: 500.0
                    onConfirm(amount)
                    onDismiss()
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(ctaLabel, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterTransactionsSheet(
    currentFilter: TransactionFilter,
    onSelectFilter: (TransactionFilter) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = SurfaceWhite) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Filter Transactions",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            )
            Spacer(modifier = Modifier.height(4.dp))
            TransactionFilter.entries.forEach { filter ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable {
                            onSelectFilter(filter)
                            onDismiss()
                        }
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = currentFilter == filter,
                        onClick = {
                            onSelectFilter(filter)
                            onDismiss()
                        }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = filter.label,
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = TextPrimary,
                            fontWeight = if (currentFilter == filter) FontWeight.Bold else FontWeight.Normal
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionReceiptSheet(
    transaction: WalletTransaction,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    @Suppress("DEPRECATION")
    val clipboard = LocalClipboardManager.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val recipientHeading = remember(transaction) {
        if (transaction.isCredit) "From : ${transaction.counterparty}" else "To : ${transaction.counterparty}"
    }
    val payeeAddress = transaction.payeeAddress.ifBlank { "Not provided" }
    val noteValue = remember(transaction) {
        when (transaction.kind) {
            TransactionKind.TOP_UP_SUCCESS, TransactionKind.TOP_UP_FAILED -> "TOP-UP"
            TransactionKind.WITHDRAW -> "REDEEM"
            TransactionKind.RECEIVED -> "RECEIVED"
            else -> "PAY"
        }
    }
    val statusText = if (transaction.isFailed) "Transaction Failed" else "Transaction Successful"
    val badgeColor = if (transaction.isFailed) AlertRed else Color(0xFF00B83E)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        containerColor = Color(0xFFFCF4FA),
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            SurfaceWhite,
                            Color(0xFFFCF5FB),
                            Color(0xFFFBF1F9)
                        )
                    )
                )
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 22.dp, vertical = 18.dp)
                .testTag("transaction_receipt_sheet"),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top-right circular Share button matching the layout
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Surface(
                    modifier = Modifier.size(48.dp),
                    shape = CircleShape,
                    color = Color(0xFFF7E5FF)
                ) {
                    IconButton(
                        onClick = {
                            val shareText = buildString {
                                appendLine("SIMULATED DEMO RECEIPT — not a real payment")
                                appendLine(recipientHeading)
                                appendLine("Amount: e₹ ${formatIndianAmount(transaction.amount)}")
                                appendLine("Status: $statusText")
                                appendLine("Date: ${transaction.dateTime}")
                                appendLine("Reference ID: ${transaction.referenceId}")
                                appendLine("Payee Address: $payeeAddress")
                                append("Transaction Note: $noteValue")
                            }
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, shareText)
                            }
                            context.startActivity(Intent.createChooser(intent, "Share Receipt"))
                        },
                        modifier = Modifier.testTag("receipt_share_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Share,
                            contentDescription = "Share receipt",
                            tint = Color(0xFFB521DB),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Centered recipient label
            DemoPreviewChip(text = "SIMULATED • DEMO ONLY")
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = recipientHeading,
                style = MaterialTheme.typography.titleMedium.copy(
                    color = TextPrimary,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Large bold amount
            Text(
                text = "e₹ ${formatIndianAmount(transaction.amount)}",
                style = MaterialTheme.typography.headlineLarge.copy(
                    color = TextPrimary,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 30.sp
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Status icon + Completed / Failed
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = if (transaction.isFailed) Icons.Rounded.Cancel else Icons.Rounded.CheckCircle,
                    contentDescription = if (transaction.isFailed) "Failed" else "Completed",
                    tint = badgeColor,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = if (transaction.isFailed) "Failed" else "Completed",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = TextPrimary,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Timestamp
            Text(
                text = transaction.dateTime,
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = TextPrimary.copy(alpha = 0.88f),
                    fontSize = 15.5.sp
                ),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(14.dp))

            HorizontalDivider(
                thickness = 1.dp,
                color = Color(0xFFBDB6C0)
            )

            Spacer(modifier = Modifier.height(42.dp))

            // Rounded white details card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = SurfaceWhite,
                shadowElevation = 2.dp,
                border = BorderStroke(0.5.dp, DividerSubtle.copy(alpha = 0.6f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 22.dp)
                ) {
                    // Transaction ID with copy button
                    Text(
                        text = "Transaction ID",
                        style = MaterialTheme.typography.titleSmall.copy(
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = transaction.referenceId,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                color = Color(0xFF6B6572),
                                fontSize = 16.sp
                            ),
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = {
                                clipboard.setText(AnnotatedString(transaction.referenceId))
                                Toast.makeText(context, "Transaction ID copied", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier.testTag("receipt_copy_id_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = "Copy Transaction ID",
                                tint = BrandPurple,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 8.dp),
                        thickness = 1.dp,
                        color = Color(0xFFBCB6C1)
                    )

                    // Payee Address (clearly demo format)
                    ReceiptDetailSection(
                        label = "Payee Address",
                        value = payeeAddress
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        thickness = 1.dp,
                        color = Color(0xFFBCB6C1)
                    )

                    // Status
                    ReceiptDetailSection(
                        label = "Status",
                        value = statusText,
                        valueColor = if (transaction.isFailed) AlertRed else Color(0xFF6B6572)
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        thickness = 1.dp,
                        color = Color(0xFFBCB6C1)
                    )

                    // Transaction Note
                    ReceiptDetailSection(
                        label = "Transaction Note",
                        value = noteValue,
                        valueColor = TextPrimary
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp),
                        thickness = 1.dp,
                        color = Color(0xFFBCB6C1)
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Clearly marked demo footer.
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OriginalBankBadge(label = "Digital Rupee Demo", compact = true)
                        Spacer(modifier = Modifier.width(12.dp))
                        DemoPreviewChip(text = "Demo Receipt")
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("receipt_close_button"),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, DividerSubtle)
            ) {
                Text(
                    text = "Done",
                    style = MaterialTheme.typography.titleSmall.copy(
                        color = BrandPurple,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun ReceiptDetailSection(
    label: String,
    value: String,
    valueColor: Color = Color(0xFF6B6572)
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall.copy(
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(
                color = valueColor,
                fontSize = 16.sp
            )
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PinSettingsSheet(
    currentPin: String,
    pinlessEnabled: Boolean,
    onUpdatePin: (String) -> Unit,
    onTogglePinless: (Boolean) -> Unit,
    onDismiss: () -> Unit
) {
    var pin by remember { mutableStateOf(currentPin) }

    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = SurfaceWhite) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "PIN Settings",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            )
            OutlinedTextField(
                value = pin,
                onValueChange = { if (it.length <= 4 && it.all(Char::isDigit)) pin = it },
                label = { Text("4-digit Demo Wallet PIN") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Send tokens without CBDC PIN",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                    )
                    Text(
                        text = "Quick small-value token transfers",
                        style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                    )
                }
                Switch(checked = pinlessEnabled, onCheckedChange = onTogglePinless)
            }
            Button(
                onClick = {
                    if (pin.length == 4) onUpdatePin(pin)
                    onDismiss()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandPurple)
            ) {
                Text("Save PIN Settings")
            }
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageSheet(
    currentLanguage: AppLanguage,
    onSelect: (AppLanguage) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = SurfaceWhite) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Change Language",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            )
            AppLanguage.entries.forEach { lang ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable {
                            onSelect(lang)
                            onDismiss()
                        }
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = currentLanguage == lang,
                        onClick = {
                            onSelect(lang)
                            onDismiss()
                        }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${lang.label} (${lang.nativeLabel})",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleInfoToggleSheet(
    title: String,
    body: String,
    toggleLabel: String? = null,
    checked: Boolean = false,
    onCheckedChange: ((Boolean) -> Unit)? = null,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = SurfaceWhite) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary)
            )
            if (toggleLabel != null && onCheckedChange != null) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = SurfaceSubtle
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(toggleLabel, style = MaterialTheme.typography.titleSmall)
                        Switch(checked = checked, onCheckedChange = onCheckedChange)
                    }
                }
            }
            Button(
                onClick = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BrandPurple)
            ) {
                Text("Done")
            }
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewComplaintSheet(
    onDismiss: () -> Unit,
    onSubmit: (subject: String, amount: String) -> Unit
) {
    var subject by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("e₹ 100.00") }

    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = SurfaceWhite) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Raise New Complaint",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            )
            OutlinedTextField(
                value = subject,
                onValueChange = { subject = it },
                label = { Text("Issue Summary") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("Related Amount (Optional)") },
                modifier = Modifier.fillMaxWidth()
            )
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
                        onSubmit(subject, amount)
                        onDismiss()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BrandPurple)
                ) {
                    Text("Submit")
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}
