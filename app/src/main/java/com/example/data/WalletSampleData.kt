package com.example.data

import com.example.model.ComplaintItem
import com.example.model.ContactPerson
import com.example.model.MerchantItem
import com.example.model.PromoSlide
import com.example.model.TransactionKind
import com.example.model.WalletProfile
import com.example.model.WalletTransaction

object WalletSampleData {

    val defaultProfile = WalletProfile(
        fullName = "MR. NAVAL KISHOR KUSHWAH",
        shortName = "NAVAL KISHOR K...",
        initials = "NA",
        maskedMobile = "********2802",
        walletAddress = "XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXD2N7sk",
        bankName = "State Bank of India",
        maskedAccountNumber = "XXXXXXXXXXXXX3006",
        ifscCode = "SBIN0009764",
        version = "3.9.0"
    )

    val initialTransactions = listOf(
        WalletTransaction(
            id = "tx_01",
            title = "UPI Payment made to Ajay Singh sengar",
            counterparty = "Ajay Singh sengar",
            amount = 15.00,
            dateTime = "29 December 2026, 11:59 AM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61229115901"
        ),
        WalletTransaction(
            id = "tx_02",
            title = "UPI Payment made to Ajay Singh sengar",
            counterparty = "Ajay Singh sengar",
            amount = 5.00,
            dateTime = "29 December 2026, 8:30 AM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61229083002"
        ),
        WalletTransaction(
            id = "tx_03",
            title = "Paid to Rajikul Mondal",
            counterparty = "Rajikul Mondal",
            amount = 10000.00,
            dateTime = "25 December 2026, 8:36 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "SBIC030XKbmEQdiaQpwbnfpYFW4lg1MxNDA"
        ),
        WalletTransaction(
            id = "tx_04",
            title = "UPI Payment made to ASHOK SINGH",
            counterparty = "ASHOK SINGH",
            amount = 10.00,
            dateTime = "28 December 2026, 5:33 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61228173304"
        ),
        WalletTransaction(
            id = "tx_05",
            title = "UPI Payment made to Mr BRAM SINGH TOMAR",
            counterparty = "Mr BRAM SINGH TOMAR",
            amount = 20.00,
            dateTime = "27 December 2026, 2:19 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61227141905"
        ),
        WalletTransaction(
            id = "tx_06",
            title = "UPI Payment made to Chotu Chuski Bhandar",
            counterparty = "Chotu Chuski Bhandar",
            amount = 10.00,
            dateTime = "26 December 2026, 5:46 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61226174606"
        ),
        WalletTransaction(
            id = "tx_07",
            title = "UPI Payment made to ASHOK SINGH",
            counterparty = "ASHOK SINGH",
            amount = 20.00,
            dateTime = "26 December 2026, 5:44 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61226174407"
        ),
        WalletTransaction(
            id = "tx_08",
            title = "UPI Payment made to Pushpendra Singh Chauhan",
            counterparty = "Pushpendra Singh Chauhan",
            amount = 20.00,
            dateTime = "26 December 2026, 5:38 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61226173808"
        ),
        WalletTransaction(
            id = "tx_09",
            title = "Paid to Rajikul Mondal",
            counterparty = "Rajikul Mondal",
            amount = 10000.00,
            dateTime = "25 December 2026, 8:36 PM",
            kind = TransactionKind.WALLET_SENT,
            referenceId = "ERU61225203609"
        ),
        WalletTransaction(
            id = "tx_10",
            title = "UPI Payment made to Ajay Singh sengar",
            counterparty = "Ajay Singh sengar",
            amount = 15.00,
            dateTime = "25 December 2026, 10:11 AM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61225101110"
        ),
        WalletTransaction(
            id = "tx_11",
            title = "UPI Payment made to Ajay Singh sengar",
            counterparty = "Ajay Singh sengar",
            amount = 10.00,
            dateTime = "25 December 2026, 8:57 AM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61225085711"
        ),
        WalletTransaction(
            id = "tx_12",
            title = "UPI Payment made to Ajay Singh sengar",
            counterparty = "Ajay Singh sengar",
            amount = 35.00,
            dateTime = "24 December 2026, 11:55 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61224235512"
        ),
        WalletTransaction(
            id = "tx_13",
            title = "UPI Payment made to Ajay Singh sengar",
            counterparty = "Ajay Singh sengar",
            amount = 90.00,
            dateTime = "22 December 2026, 12:15 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61222121513"
        ),
        WalletTransaction(
            id = "tx_14",
            title = "UPI Payment made to Mr VINOD JAIN",
            counterparty = "Mr VINOD JAIN",
            amount = 50.00,
            dateTime = "21 December 2026, 5:22 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61221172214"
        ),
        WalletTransaction(
            id = "tx_15",
            title = "UPI Payment made to V K DORMENTS",
            counterparty = "V K DORMENTS",
            amount = 30.00,
            dateTime = "21 December 2026, 4:51 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61221165115"
        ),
        WalletTransaction(
            id = "tx_16",
            title = "Received from MR. RAKESH RAKESH",
            counterparty = "MR. RAKESH RAKESH",
            amount = 500.00,
            dateTime = "20 December 2026, 6:10 PM",
            kind = TransactionKind.RECEIVED,
            referenceId = "ERU61220181016"
        ),
        WalletTransaction(
            id = "tx_17",
            title = "Received from NAVAL KISHOR KUSHWAH",
            counterparty = "NAVAL KISHOR KUSHWAH",
            amount = 1.00,
            dateTime = "18 December 2026, 5:05 PM",
            kind = TransactionKind.RECEIVED,
            referenceId = "ERU61218170517"
        ),
        WalletTransaction(
            id = "tx_18",
            title = "Paid to NAVAL KISHOR KUSHWAH",
            counterparty = "NAVAL KISHOR KUSHWAH",
            amount = 1.00,
            dateTime = "18 December 2026, 5:00 PM",
            kind = TransactionKind.WALLET_SENT,
            referenceId = "ERU61218170018"
        ),
        WalletTransaction(
            id = "tx_19",
            title = "Transfer to NAVAL KISHOR KUSHWAH failed",
            counterparty = "NAVAL KISHOR KUSHWAH",
            amount = 1.00,
            dateTime = "18 December 2026, 4:59 PM",
            kind = TransactionKind.TRANSFER_FAILED,
            referenceId = "ERU61218165919"
        ),
        WalletTransaction(
            id = "tx_20",
            title = "Paid to NAVAL KISHOR KUSHWAH",
            counterparty = "NAVAL KISHOR KUSHWAH",
            amount = 100.00,
            dateTime = "14 December 2026, 3:21 PM",
            kind = TransactionKind.WALLET_SENT,
            referenceId = "ERU61214152120"
        ),
        WalletTransaction(
            id = "tx_20a",
            title = "UPI Payment made to Akash Babasaheb Dhere",
            counterparty = "Akash Babasaheb Dhere",
            amount = 401.00,
            dateTime = "26 October 2026, 8:42 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61026204201"
        ),
        WalletTransaction(
            id = "tx_20b",
            title = "UPI Payment made to Johny",
            counterparty = "Johny",
            amount = 401.00,
            dateTime = "26 October 2026, 8:41 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61026204102"
        ),
        WalletTransaction(
            id = "tx_20c",
            title = "UPI Payment made to Vs Mehta Vida cf Trading Private Limited",
            counterparty = "Vs Mehta Vida cf Trading Private Limited",
            amount = 485.00,
            dateTime = "26 October 2026, 8:33 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61026203303"
        ),
        WalletTransaction(
            id = "tx_20d",
            title = "UPI Payment made to PRINCE",
            counterparty = "PRINCE",
            amount = 420.00,
            dateTime = "26 October 2026, 8:18 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "ERU61026201804"
        ),
        WalletTransaction(
            id = "tx_20e",
            title = "Top-Up Successful",
            counterparty = "Linked Bank Account",
            amount = 430.00,
            dateTime = "26 October 2026, 8:15 PM",
            kind = TransactionKind.TOP_UP_SUCCESS,
            referenceId = "ERU61026201505"
        ),
        WalletTransaction(
            id = "tx_21",
            title = "Add Balance Failed",
            counterparty = "Self Wallet Load",
            amount = 3000.00,
            dateTime = "26 October 2026, 7:51 AM",
            kind = TransactionKind.TOP_UP_FAILED,
            referenceId = "ERU61026075121"
        ),
        WalletTransaction(
            id = "tx_22",
            title = "Top-Up Successful",
            counterparty = "Linked Bank Account",
            amount = 1000.00,
            dateTime = "25 October 2026, 8:32 PM",
            kind = TransactionKind.TOP_UP_SUCCESS,
            referenceId = "ERU61025203222"
        ),
        WalletTransaction(
            id = "tx_23",
            title = "Add Balance Failed",
            counterparty = "Self Wallet Load",
            amount = 1000.00,
            dateTime = "25 October 2026, 8:31 PM",
            kind = TransactionKind.TOP_UP_FAILED,
            referenceId = "ERU61025203123"
        ),
        WalletTransaction(
            id = "tx_24",
            title = "Add Balance Failed",
            counterparty = "Self Wallet Load",
            amount = 4000.00,
            dateTime = "25 October 2026, 8:30 PM",
            kind = TransactionKind.TOP_UP_FAILED,
            referenceId = "ERU61025203024"
        ),
        WalletTransaction(
            id = "tx_25",
            title = "Add Balance Failed",
            counterparty = "Self Wallet Load",
            amount = 4001.00,
            dateTime = "25 October 2026, 8:22 PM",
            kind = TransactionKind.TOP_UP_FAILED,
            referenceId = "ERU61025202225"
        ),
        WalletTransaction(
            id = "tx_26",
            title = "Paid to Wasim Raja",
            counterparty = "Wasim Raja",
            amount = 3850.00,
            dateTime = "25 October 2026, 8:06 PM",
            kind = TransactionKind.WALLET_SENT,
            referenceId = "SBIC0FDXXR1fygJHIqA71kUoYz54BOVql6V",
            payeeAddress = "a61314c429c74dd18b4c82f2039d462a@draxisbank",
            note = "PAY"
        ),
        WalletTransaction(
            id = "tx_27",
            title = "Top-Up Successful",
            counterparty = "Linked Bank Account",
            amount = 3851.00,
            dateTime = "25 October 2026, 7:57 PM",
            kind = TransactionKind.TOP_UP_SUCCESS,
            referenceId = "ERU61025195727"
        )
    )

    val initialPeople = listOf(
        ContactPerson(
            id = "p_1",
            displayName = "NAVAL\nKISHOR K...",
            fullName = "NAVAL KISHOR KUSHWAH",
            initials = "NA",
            mobileSuffix = "2802"
        ),
        ContactPerson(
            id = "p_2",
            displayName = "Ajay Singh\nsengar",
            fullName = "Ajay Singh sengar",
            initials = "AS",
            mobileSuffix = "4419"
        ),
        ContactPerson(
            id = "p_3",
            displayName = "Rajikul\nMondal",
            fullName = "Rajikul Mondal",
            initials = "RM",
            mobileSuffix = "7731"
        ),
        ContactPerson(
            id = "p_4",
            displayName = "ASHOK\nSINGH",
            fullName = "ASHOK SINGH",
            initials = "AK",
            mobileSuffix = "9120"
        )
    )

    val initialMerchants = listOf(
        MerchantItem(
            id = "m_1",
            name = "Chotu Chuski Bhandar",
            category = "Food & Beverages",
            initials = "CC"
        ),
        MerchantItem(
            id = "m_2",
            name = "V K DORMENTS",
            category = "Retail Store",
            initials = "VK"
        ),
        MerchantItem(
            id = "m_3",
            name = "Mr VINOD JAIN",
            category = "General Store",
            initials = "VJ"
        )
    )

    val promoSlides = listOf(
        PromoSlide(
            badge = "New",
            title = "Congratulations!",
            subtitle = "Now, you can easily send\ntokens without a CBDC PIN",
            cta = "Enable now"
        ),
        PromoSlide(
            badge = "Tip",
            title = "Auto Load Ready",
            subtitle = "Set up automatic wallet top-ups\nfor seamless daily payments",
            cta = "Manage"
        ),
        PromoSlide(
            badge = "Fast",
            title = "Scan & Pay Instant",
            subtitle = "Pay any interoperable QR code\nwith zero transaction fees",
            cta = "Scan QR"
        ),
        PromoSlide(
            badge = "Safe",
            title = "Cash, but Digital!",
            subtitle = "Protected by device biometrics\nand wallet PIN verification",
            cta = "Security"
        )
    )

    val initialComplaints = listOf(
        ComplaintItem(
            id = "CMP-40291",
            subject = "Add Balance Failed (Ref: ERU61026075121)",
            date = "26 Oct 2026",
            status = "Resolved",
            amountLabel = "e₹ 3,000.00"
        ),
        ComplaintItem(
            id = "CMP-39814",
            subject = "Transfer pending status check",
            date = "18 Dec 2026",
            status = "Closed",
            amountLabel = "e₹ 1.00"
        )
    )
}
