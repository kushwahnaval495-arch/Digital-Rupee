package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.WalletSampleData
import com.example.model.AppLanguage
import com.example.model.AppScreen
import com.example.model.ComplaintItem
import com.example.model.TransactionFilter
import com.example.model.TransactionKind
import com.example.model.WalletTransaction
import com.example.model.WalletUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WalletViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        WalletUiState(
            profile = WalletSampleData.defaultProfile,
            transactions = WalletSampleData.initialTransactions,
            people = WalletSampleData.initialPeople,
            merchants = WalletSampleData.initialMerchants,
            promoSlides = WalletSampleData.promoSlides,
            complaints = WalletSampleData.initialComplaints
        )
    )
    val uiState: StateFlow<WalletUiState> = _uiState.asStateFlow()

    private var hasShownHistoryLoader = false

    init {
        viewModelScope.launch {
            delay(1300)
            _uiState.update { state ->
                if (state.currentScreen == AppScreen.SPLASH_INTRO) {
                    state.copy(
                        currentScreen = AppScreen.SPLASH_LOCK,
                        showUnlockSheet = true
                    )
                } else {
                    state
                }
            }
        }
    }

    fun openUnlockSheet() {
        _uiState.update { it.copy(showUnlockSheet = true) }
    }

    fun dismissUnlockSheet() {
        _uiState.update { it.copy(showUnlockSheet = false) }
    }

    fun openPinDialog() {
        _uiState.update { it.copy(showPinDialog = true) }
    }

    fun dismissPinDialog() {
        _uiState.update { it.copy(showPinDialog = false) }
    }

    fun unlockApp() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    showUnlockSheet = false,
                    showPinDialog = false,
                    currentScreen = AppScreen.HOME,
                    previousTabScreen = AppScreen.HOME
                )
            }
        }
    }

    fun lockApp() {
        _uiState.update {
            it.copy(
                currentScreen = AppScreen.SPLASH_LOCK,
                showUnlockSheet = true,
                showPinDialog = false
            )
        }
    }

    fun navigateTo(screen: AppScreen) {
        val prev = _uiState.value.currentScreen
        _uiState.update {
            val isMainTab = screen == AppScreen.HOME ||
                screen == AppScreen.SUPPORT ||
                screen == AppScreen.COMPLAINTS ||
                screen == AppScreen.HISTORY
            it.copy(
                currentScreen = screen,
                previousTabScreen = if (isMainTab) screen else it.previousTabScreen
            )
        }

        if (screen == AppScreen.HISTORY && !hasShownHistoryLoader && prev != AppScreen.HISTORY) {
            hasShownHistoryLoader = true
            triggerBriefLoader("Please Wait…", 950L)
        }
    }

    fun navigateBack() {
        val current = _uiState.value.currentScreen
        val destination = when (current) {
            AppScreen.YOUR_WALLET -> AppScreen.PROFILE
            AppScreen.PROFILE -> AppScreen.HOME
            AppScreen.TRANSACTION_DETAILS -> AppScreen.HISTORY
            AppScreen.HISTORY -> AppScreen.HOME
            AppScreen.SUPPORT -> AppScreen.HOME
            AppScreen.COMPLAINTS -> AppScreen.HOME
            AppScreen.QR_SCANNER -> _uiState.value.previousTabScreen
            AppScreen.HOME -> AppScreen.HOME
            AppScreen.SPLASH_LOCK -> AppScreen.SPLASH_LOCK
            AppScreen.SPLASH_INTRO -> AppScreen.SPLASH_INTRO
        }
        _uiState.update {
            it.copy(
                currentScreen = destination,
                selectedTransaction = if (current == AppScreen.TRANSACTION_DETAILS) {
                    null
                } else {
                    it.selectedTransaction
                }
            )
        }
    }

    fun refreshHistoryWithLoader() {
        triggerBriefLoader("Please Wait…", 900L)
    }

    private fun triggerBriefLoader(message: String, durationMs: Long) {
        viewModelScope.launch {
            _uiState.update { it.copy(showLoadingDialog = true, loadingMessage = message) }
            delay(durationMs)
            _uiState.update { it.copy(showLoadingDialog = false) }
        }
    }

    fun toggleBalanceVisibility() {
        _uiState.update { it.copy(isBalanceVisible = !it.isBalanceVisible) }
    }

    fun toggleAutoLoad(enabled: Boolean) {
        _uiState.update {
            it.copy(
                autoLoadEnabled = enabled,
                statusBannerMessage = if (enabled) "Auto Load Wallet enabled (Demo)" else "Auto Load Wallet turned off"
            )
        }
    }

    fun toggleAutoRedeem(enabled: Boolean) {
        _uiState.update {
            it.copy(
                autoRedeemEnabled = enabled,
                statusBannerMessage = if (enabled) "Auto Redeem enabled" else "Auto Redeem turned off"
            )
        }
    }

    fun enablePinlessTokens(enabled: Boolean) {
        _uiState.update {
            it.copy(
                pinlessTokensEnabled = enabled,
                statusBannerMessage = if (enabled) "PIN-less tokens enabled for small spends" else "CBDC PIN required for all sends"
            )
        }
    }

    fun activateMobileNumber() {
        _uiState.update {
            it.copy(
                mobileActivated = true,
                statusBannerMessage = "Mobile ********2802 linked in demo profile"
            )
        }
    }

    fun updateLanguage(language: AppLanguage) {
        _uiState.update {
            it.copy(
                language = language,
                statusBannerMessage = "Language set to ${language.nativeLabel}"
            )
        }
    }

    fun updatePin(newPin: String) {
        _uiState.update {
            it.copy(
                savedPin = newPin,
                statusBannerMessage = "Demo Wallet PIN updated"
            )
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun updateFilter(filter: TransactionFilter) {
        _uiState.update { it.copy(activeFilter = filter) }
    }

    fun selectTransaction(transaction: WalletTransaction?) {
        _uiState.update {
            it.copy(
                selectedTransaction = transaction,
                currentScreen = if (transaction != null) {
                    AppScreen.TRANSACTION_DETAILS
                } else {
                    AppScreen.HISTORY
                }
            )
        }
    }

    fun clearStatusMessage() {
        _uiState.update { it.copy(statusBannerMessage = null) }
    }

    fun performSend(
        recipient: String,
        payeeAddress: String,
        amount: Double,
        note: String,
        isUpi: Boolean = false
    ): Boolean {
        val state = _uiState.value
        val validRecipient = recipient.trim()
        val validPayeeAddress = payeeAddress.trim()
        if (validRecipient.isBlank() || validPayeeAddress.isBlank() || note.isBlank() ||
            !amount.isFinite() || amount <= 0.0
        ) {
            _uiState.update { it.copy(statusBannerMessage = "Enter a receiver, payee address, note, and valid amount") }
            return false
        }
        if (amount > state.balance) {
            _uiState.update { it.copy(statusBannerMessage = "Insufficient demo wallet balance") }
            return false
        }
        val kind = if (isUpi) TransactionKind.UPI_SENT else TransactionKind.WALLET_SENT
        val title = "Paid to $validRecipient"
        val newTx = WalletTransaction(
            id = "tx_${System.currentTimeMillis()}",
            title = title,
            counterparty = validRecipient,
            amount = amount,
            dateTime = currentFormattedTimestamp(),
            kind = kind,
            referenceId = "ERU${System.currentTimeMillis().toString().takeLast(11)}",
            payeeAddress = validPayeeAddress,
            note = note.trim()
        )
        _uiState.update {
            it.copy(
                balance = state.balance - amount,
                transactions = listOf(newTx) + it.transactions,
                statusBannerMessage = "Sent e₹ ${com.example.model.formatIndianAmount(amount)} to $validRecipient (Demo)"
            )
        }
        return true
    }

    fun performAddBalance(amount: Double) {
        val newTx = WalletTransaction(
            id = "tx_${System.currentTimeMillis()}",
            title = "Top-Up Successful",
            counterparty = "Linked Bank Account",
            amount = amount,
            dateTime = currentFormattedTimestamp(),
            kind = TransactionKind.TOP_UP_SUCCESS,
            referenceId = "ERU${System.currentTimeMillis().toString().takeLast(11)}"
        )
        _uiState.update {
            it.copy(
                balance = it.balance + amount,
                transactions = listOf(newTx) + it.transactions,
                isBalanceVisible = true,
                statusBannerMessage = "Added e₹ ${com.example.model.formatIndianAmount(amount)} to wallet (Demo)"
            )
        }
    }

    fun performWithdraw(amount: Double) {
        val state = _uiState.value
        val actualAmount = amount.coerceAtMost(state.balance)
        val newTx = WalletTransaction(
            id = "tx_${System.currentTimeMillis()}",
            title = "Redeemed to Linked Bank Account",
            counterparty = state.profile.bankName,
            amount = actualAmount,
            dateTime = currentFormattedTimestamp(),
            kind = TransactionKind.WITHDRAW,
            referenceId = "ERU${System.currentTimeMillis().toString().takeLast(11)}"
        )
        _uiState.update {
            it.copy(
                balance = (state.balance - actualAmount).coerceAtLeast(0.0),
                transactions = listOf(newTx) + it.transactions,
                statusBannerMessage = "Withdrew e₹ ${com.example.model.formatIndianAmount(actualAmount)} to bank (Demo)"
            )
        }
    }

    fun submitComplaint(subject: String, amountLabel: String) {
        val item = ComplaintItem(
            id = "CMP-${(50000..99999).random()}",
            subject = subject.trim().ifBlank { "Transaction Inquiry" },
            date = SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH).format(Date()),
            status = "In Review",
            amountLabel = amountLabel.ifBlank { "N/A" }
        )
        _uiState.update {
            it.copy(
                complaints = listOf(item) + it.complaints,
                statusBannerMessage = "Complaint ${item.id} logged (Demo)"
            )
        }
    }

    fun getFilteredTransactions(state: WalletUiState): List<WalletTransaction> {
        val query = state.searchQuery.trim().lowercase(Locale.ENGLISH)
        return state.transactions
            .sortedBy { it.id != WalletSampleData.PINNED_DEMO_TRANSACTION_ID }
            .filter { tx ->
                val matchesFilter = when (state.activeFilter) {
                    TransactionFilter.ALL -> true
                    TransactionFilter.SENT -> tx.kind == TransactionKind.UPI_SENT ||
                        tx.kind == TransactionKind.WALLET_SENT ||
                        tx.kind == TransactionKind.WITHDRAW
                    TransactionFilter.RECEIVED -> tx.kind == TransactionKind.RECEIVED
                    TransactionFilter.TOP_UP -> tx.kind == TransactionKind.TOP_UP_SUCCESS ||
                        tx.kind == TransactionKind.TOP_UP_FAILED
                    TransactionFilter.FAILED -> tx.isFailed
                }
                val matchesQuery = query.isEmpty() ||
                    tx.historyTitle.lowercase(Locale.ENGLISH).contains(query) ||
                    tx.counterparty.lowercase(Locale.ENGLISH).contains(query) ||
                    tx.dateTime.lowercase(Locale.ENGLISH).contains(query) ||
                    tx.amount.toString().contains(query)
                matchesFilter && matchesQuery
            }
    }

    private fun currentFormattedTimestamp(): String {
        val formatter = SimpleDateFormat("dd MMMM yyyy, h:mm a", Locale.ENGLISH)
        return formatter.format(Date())
    }
}
