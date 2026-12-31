package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppScreen
import com.example.ui.components.PleaseWaitDialog
import com.example.ui.components.WalletBottomNavBar
import com.example.ui.dialogs.ActiveSheet
import com.example.ui.dialogs.AddOrWithdrawSheet
import com.example.ui.dialogs.FilterTransactionsSheet
import com.example.ui.dialogs.LanguageSheet
import com.example.ui.dialogs.NewComplaintSheet
import com.example.ui.dialogs.PinSettingsSheet
import com.example.ui.dialogs.SendMoneySheet
import com.example.ui.dialogs.SimpleInfoToggleSheet
import com.example.ui.screens.ComplaintsScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ScannerScreen
import com.example.ui.screens.SplashIntroScreen
import com.example.ui.screens.SplashLockScreen
import com.example.ui.screens.SupportScreen
import com.example.ui.screens.TransactionDetailsScreen
import com.example.ui.screens.YourWalletScreen
import com.example.ui.theme.DigitalRupeeTheme
import com.example.viewmodel.WalletViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.Transparent.toArgb()),
            navigationBarStyle = SystemBarStyle.light(Color.Transparent.toArgb(), Color.Transparent.toArgb())
        )
        setContent {
            DigitalRupeeTheme {
                DigitalRupeeApp()
            }
        }
    }
}

@Composable
fun DigitalRupeeApp(
    viewModel: WalletViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    var activeSheet by remember { mutableStateOf(ActiveSheet.NONE) }
    var sendRecipientPrefill by remember { mutableStateOf("") }

    LaunchedEffect(uiState.statusBannerMessage) {
        val message = uiState.statusBannerMessage
        if (!message.isNullOrBlank()) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearStatusMessage()
        }
    }

    val showBottomBar = uiState.currentScreen == AppScreen.PROFILE ||
        uiState.currentScreen == AppScreen.SUPPORT ||
        uiState.currentScreen == AppScreen.COMPLAINTS ||
        uiState.currentScreen == AppScreen.HISTORY

    val filteredTransactions = remember(uiState.transactions, uiState.searchQuery, uiState.activeFilter) {
        viewModel.getFilteredTransactions(uiState)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AnimatedContent(
            targetState = uiState.currentScreen,
            transitionSpec = {
                val depthOrder = listOf(
                    AppScreen.SPLASH_INTRO,
                    AppScreen.SPLASH_LOCK,
                    AppScreen.HOME,
                    AppScreen.SUPPORT,
                    AppScreen.COMPLAINTS,
                    AppScreen.HISTORY,
                    AppScreen.QR_SCANNER,
                    AppScreen.PROFILE,
                    AppScreen.YOUR_WALLET,
                    AppScreen.TRANSACTION_DETAILS
                )
                val fromIndex = depthOrder.indexOf(initialState)
                val toIndex = depthOrder.indexOf(targetState)
                val isForward = toIndex >= fromIndex

                if (initialState == AppScreen.SPLASH_INTRO || targetState == AppScreen.SPLASH_INTRO) {
                    fadeIn(tween(260)) togetherWith fadeOut(tween(200))
                } else if (isForward) {
                    (slideInHorizontally(
                        animationSpec = tween(280, easing = FastOutSlowInEasing),
                        initialOffsetX = { (it * 0.28f).toInt() }
                    ) + fadeIn(tween(220))) togetherWith (slideOutHorizontally(
                        animationSpec = tween(240, easing = FastOutSlowInEasing),
                        targetOffsetX = { -(it * 0.18f).toInt() }
                    ) + fadeOut(tween(180)))
                } else {
                    (slideInHorizontally(
                        animationSpec = tween(280, easing = FastOutSlowInEasing),
                        initialOffsetX = { -(it * 0.22f).toInt() }
                    ) + fadeIn(tween(220))) togetherWith (slideOutHorizontally(
                        animationSpec = tween(240, easing = FastOutSlowInEasing),
                        targetOffsetX = { (it * 0.28f).toInt() }
                    ) + fadeOut(tween(180)))
                }
            },
            label = "screen_transition",
            modifier = Modifier.fillMaxSize()
        ) { screen ->
            when (screen) {
                AppScreen.SPLASH_INTRO -> SplashIntroScreen()

                AppScreen.SPLASH_LOCK -> SplashLockScreen(
                    version = uiState.profile.version,
                    showUnlockSheet = uiState.showUnlockSheet,
                    showPinDialog = uiState.showPinDialog,
                    savedPin = uiState.savedPin,
                    onOpenUnlockSheet = viewModel::openUnlockSheet,
                    onDismissUnlockSheet = viewModel::dismissUnlockSheet,
                    onOpenPinDialog = viewModel::openPinDialog,
                    onDismissPinDialog = viewModel::dismissPinDialog,
                    onUnlockSuccess = viewModel::unlockApp
                )

                AppScreen.HOME -> HomeScreen(
                    uiState = uiState,
                    onProfileClick = { viewModel.navigateTo(AppScreen.PROFILE) },
                    onMyQrClick = { viewModel.navigateTo(AppScreen.PROFILE) },
                    onLockClick = viewModel::lockApp,
                    onToggleBalance = viewModel::toggleBalanceVisibility,
                    onSendClick = {
                        sendRecipientPrefill = ""
                        activeSheet = ActiveSheet.SEND
                    },
                    onAddBalanceClick = { activeSheet = ActiveSheet.ADD_BALANCE },
                    onWithdrawClick = { activeSheet = ActiveSheet.WITHDRAW },
                    onAutoLoadToggle = viewModel::toggleAutoLoad,
                    onPromoCtaClick = { index ->
                        when (index) {
                            0 -> activeSheet = ActiveSheet.PIN_SETTINGS
                            1 -> viewModel.toggleAutoLoad(!uiState.autoLoadEnabled)
                            2 -> viewModel.navigateTo(AppScreen.QR_SCANNER)
                            else -> activeSheet = ActiveSheet.PIN_SETTINGS
                        }
                    },
                    onPersonClick = { person ->
                        sendRecipientPrefill = person.fullName
                        activeSheet = ActiveSheet.SEND
                    },
                    onMerchantClick = { merchant ->
                        sendRecipientPrefill = merchant.name
                        activeSheet = ActiveSheet.SEND
                    },
                    onNavigateScreen = viewModel::navigateTo
                )

                AppScreen.PROFILE -> ProfileScreen(
                    uiState = uiState,
                    onBack = viewModel::navigateBack,
                    onAboutWalletClick = { viewModel.navigateTo(AppScreen.YOUR_WALLET) },
                    onPinSettingsClick = { activeSheet = ActiveSheet.PIN_SETTINGS },
                    onCollectClick = { activeSheet = ActiveSheet.COLLECT_RUPEE },
                    onAutoRedeemClick = { activeSheet = ActiveSheet.AUTO_REDEEM },
                    onLanguageClick = { activeSheet = ActiveSheet.LANGUAGE },
                    onAadhaarWalletClick = { activeSheet = ActiveSheet.AADHAAR_WALLET },
                    onNavigateScreen = viewModel::navigateTo
                )

                AppScreen.YOUR_WALLET -> YourWalletScreen(
                    uiState = uiState,
                    onBack = viewModel::navigateBack,
                    onActivateMobile = viewModel::activateMobileNumber
                )

                AppScreen.HISTORY -> HistoryScreen(
                    transactions = filteredTransactions,
                    searchQuery = uiState.searchQuery,
                    activeFilter = uiState.activeFilter,
                    onBack = viewModel::navigateBack,
                    onSearchChange = viewModel::updateSearchQuery,
                    onFilterClick = { activeSheet = ActiveSheet.FILTER_HISTORY },
                    onRefreshClick = viewModel::refreshHistoryWithLoader,
                    onTransactionClick = viewModel::selectTransaction
                )

                AppScreen.TRANSACTION_DETAILS -> uiState.selectedTransaction?.let { transaction ->
                    TransactionDetailsScreen(
                        transaction = transaction,
                        onBack = viewModel::navigateBack
                    )
                } ?: HistoryScreen(
                    transactions = filteredTransactions,
                    searchQuery = uiState.searchQuery,
                    activeFilter = uiState.activeFilter,
                    onBack = viewModel::navigateBack,
                    onSearchChange = viewModel::updateSearchQuery,
                    onFilterClick = { activeSheet = ActiveSheet.FILTER_HISTORY },
                    onRefreshClick = viewModel::refreshHistoryWithLoader,
                    onTransactionClick = viewModel::selectTransaction
                )

                AppScreen.SUPPORT -> SupportScreen(
                    onBack = viewModel::navigateBack,
                    onOpenComplaints = { viewModel.navigateTo(AppScreen.COMPLAINTS) }
                )

                AppScreen.COMPLAINTS -> ComplaintsScreen(
                    complaints = uiState.complaints,
                    onBack = viewModel::navigateBack,
                    onNewComplaintClick = { activeSheet = ActiveSheet.NEW_COMPLAINT }
                )

                AppScreen.QR_SCANNER -> ScannerScreen(
                    merchants = uiState.merchants,
                    onBack = viewModel::navigateBack,
                    onShowMyQr = { viewModel.navigateTo(AppScreen.PROFILE) },
                    onQuickPayMerchant = { merchant ->
                        sendRecipientPrefill = merchant.name
                        viewModel.navigateTo(AppScreen.HOME)
                        activeSheet = ActiveSheet.SEND
                    }
                )
            }
        }

        // Persistent Bottom Nav Bar with elevated floating QR Scanner FAB
        if (showBottomBar) {
            WalletBottomNavBar(
                currentScreen = uiState.currentScreen,
                onSelectScreen = viewModel::navigateTo,
                onScanClick = { viewModel.navigateTo(AppScreen.QR_SCANNER) },
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }

        // Snackbar positioned neatly above bottom nav bar
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = if (showBottomBar) 94.dp else 24.dp, start = 16.dp, end = 16.dp)
        )

        // Please Wait... modal matching the attachment
        if (uiState.showLoadingDialog) {
            PleaseWaitDialog(message = uiState.loadingMessage)
        }

        // Interactive sheets & dialogs
        when (activeSheet) {
            ActiveSheet.SEND -> SendMoneySheet(
                initialRecipient = sendRecipientPrefill,
                onDismiss = { activeSheet = ActiveSheet.NONE },
                onConfirmSend = viewModel::performSend
            )

            ActiveSheet.ADD_BALANCE -> AddOrWithdrawSheet(
                title = "Add Balance to Wallet",
                ctaLabel = "Add Balance (Demo)",
                noteText = "Please do not use Credit Card to load CBDC Wallet. Simulated bank transfer only.",
                onDismiss = { activeSheet = ActiveSheet.NONE },
                onConfirm = viewModel::performAddBalance
            )

            ActiveSheet.WITHDRAW -> AddOrWithdrawSheet(
                title = "Withdraw to Bank Account",
                ctaLabel = "Withdraw Now (Demo)",
                noteText = "Redeem digital rupee balance to ${uiState.profile.bankName} (${uiState.profile.maskedAccountNumber}).",
                onDismiss = { activeSheet = ActiveSheet.NONE },
                onConfirm = viewModel::performWithdraw
            )

            ActiveSheet.FILTER_HISTORY -> FilterTransactionsSheet(
                currentFilter = uiState.activeFilter,
                onSelectFilter = viewModel::updateFilter,
                onDismiss = { activeSheet = ActiveSheet.NONE }
            )

            ActiveSheet.PIN_SETTINGS -> PinSettingsSheet(
                currentPin = uiState.savedPin,
                pinlessEnabled = uiState.pinlessTokensEnabled,
                onUpdatePin = viewModel::updatePin,
                onTogglePinless = viewModel::enablePinlessTokens,
                onDismiss = { activeSheet = ActiveSheet.NONE }
            )

            ActiveSheet.COLLECT_RUPEE -> SimpleInfoToggleSheet(
                title = "Collect Digital Rupee",
                body = "Share your demo QR code or masked mobile number (${uiState.profile.maskedMobile}) to receive simulated digital rupee tokens.",
                onDismiss = { activeSheet = ActiveSheet.NONE }
            )

            ActiveSheet.AUTO_REDEEM -> SimpleInfoToggleSheet(
                title = "Auto Redeem",
                body = "Automatically redeem eligible e₹ tokens back into your linked savings account at the end of the day.",
                toggleLabel = "Enable Auto Redeem",
                checked = uiState.autoRedeemEnabled,
                onCheckedChange = viewModel::toggleAutoRedeem,
                onDismiss = { activeSheet = ActiveSheet.NONE }
            )

            ActiveSheet.LANGUAGE -> LanguageSheet(
                currentLanguage = uiState.language,
                onSelect = viewModel::updateLanguage,
                onDismiss = { activeSheet = ActiveSheet.NONE }
            )

            ActiveSheet.AADHAAR_WALLET -> SimpleInfoToggleSheet(
                title = "Aadhaar Wallet",
                body = "Aadhaar-linked wallet verification is unavailable in offline demo mode. Your masked profile remains ready to preview.",
                onDismiss = { activeSheet = ActiveSheet.NONE }
            )

            ActiveSheet.NEW_COMPLAINT -> NewComplaintSheet(
                onDismiss = { activeSheet = ActiveSheet.NONE },
                onSubmit = viewModel::submitComplaint
            )

            ActiveSheet.NONE -> Unit
        }

    }
}
