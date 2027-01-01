package com.example.model

import androidx.compose.runtime.Immutable

enum class AppScreen {
    SPLASH_INTRO,
    SPLASH_LOCK,
    HOME,
    PROFILE,
    YOUR_WALLET,
    HISTORY,
    TRANSACTION_DETAILS,
    SUPPORT,
    COMPLAINTS,
    QR_SCANNER
}

enum class TransactionKind {
    UPI_SENT,
    WALLET_SENT,
    RECEIVED,
    TOP_UP_SUCCESS,
    TOP_UP_FAILED,
    TRANSFER_FAILED,
    WITHDRAW
}

enum class TransactionFilter(val label: String) {
    ALL("All"),
    SENT("Sent"),
    RECEIVED("Received"),
    TOP_UP("Top-Up"),
    FAILED("Failed")
}

enum class AppLanguage(val label: String, val nativeLabel: String) {
    ENGLISH("English", "English"),
    HINDI("Hindi", "हिन्दी")
}

@Immutable
data class WalletProfile(
    val fullName: String,
    val shortName: String,
    val initials: String,
    val maskedMobile: String,
    val walletAddress: String,
    val bankName: String,
    val maskedAccountNumber: String,
    val ifscCode: String,
    val version: String
)

@Immutable
data class WalletTransaction(
    val id: String,
    val title: String,
    val counterparty: String,
    val amount: Double,
    val dateTime: String,
    val kind: TransactionKind,
    val referenceId: String,
    val payeeAddress: String = "",
    val note: String = ""
) {
    val historyTitle: String
        get() = when (kind) {
            TransactionKind.UPI_SENT, TransactionKind.WALLET_SENT -> "Paid to $counterparty"
            TransactionKind.RECEIVED -> "Received from $counterparty"
            TransactionKind.TOP_UP_SUCCESS -> "Wallet top-up successful"
            TransactionKind.TOP_UP_FAILED -> "Wallet top-up failed"
            TransactionKind.TRANSFER_FAILED -> "Transfer to $counterparty failed"
            TransactionKind.WITHDRAW -> "Redeemed to $counterparty"
        }

    val isFailed: Boolean
        get() = kind == TransactionKind.TOP_UP_FAILED || kind == TransactionKind.TRANSFER_FAILED

    val isCredit: Boolean
        get() = kind == TransactionKind.RECEIVED || kind == TransactionKind.TOP_UP_SUCCESS

    val formattedAmount: String
        get() {
            val amountText = formatIndianAmount(amount)
            return when {
                isCredit -> "+e₹ $amountText"
                else -> "e₹ $amountText"
            }
        }
}

@Immutable
data class ContactPerson(
    val id: String,
    val displayName: String,
    val fullName: String,
    val initials: String,
    val mobileSuffix: String
)

@Immutable
data class MerchantItem(
    val id: String,
    val name: String,
    val category: String,
    val initials: String
)

@Immutable
data class PromoSlide(
    val badge: String,
    val title: String,
    val subtitle: String,
    val cta: String
)

@Immutable
data class ComplaintItem(
    val id: String,
    val subject: String,
    val date: String,
    val status: String,
    val amountLabel: String
)

@Immutable
data class WalletUiState(
    val currentScreen: AppScreen = AppScreen.SPLASH_INTRO,
    val previousTabScreen: AppScreen = AppScreen.HOME,
    val showUnlockSheet: Boolean = false,
    val showPinDialog: Boolean = false,
    val showLoadingDialog: Boolean = false,
    val loadingMessage: String = "Please Wait…",
    val isBalanceVisible: Boolean = false,
    val balance: Double = 12450.00,
    val autoLoadEnabled: Boolean = false,
    val autoRedeemEnabled: Boolean = false,
    val pinlessTokensEnabled: Boolean = false,
    val mobileActivated: Boolean = false,
    val language: AppLanguage = AppLanguage.ENGLISH,
    val profile: WalletProfile,
    val transactions: List<WalletTransaction>,
    val people: List<ContactPerson>,
    val merchants: List<MerchantItem>,
    val promoSlides: List<PromoSlide>,
    val complaints: List<ComplaintItem>,
    val searchQuery: String = "",
    val activeFilter: TransactionFilter = TransactionFilter.ALL,
    val selectedTransaction: WalletTransaction? = null,
    val statusBannerMessage: String? = null,
    val savedPin: String = "1234"
)

fun formatIndianAmount(amount: Double): String {
    val whole = amount.toLong()
    val paise = ((amount - whole) * 100.0 + 0.5).toInt().coerceIn(0, 99)
    val wholeStr = whole.toString()
    val formattedWhole = if (wholeStr.length <= 3) {
        wholeStr
    } else {
        val lastThree = wholeStr.takeLast(3)
        val remaining = wholeStr.dropLast(3)
        val grouped = remaining.reversed().chunked(2).joinToString(",").reversed()
        "$grouped,$lastThree"
    }
    return "$formattedWhole.${paise.toString().padStart(2, '0')}"
}
