package com.example

import com.example.data.WalletSampleData
import com.example.model.TransactionKind
import com.example.model.WalletTransaction
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WalletTransactionTest {

    @Test
    fun `seeded demo transaction is first with complete receipt data`() {
        val transaction = WalletSampleData.initialTransactions.first()

        assertEquals(WalletSampleData.PINNED_DEMO_TRANSACTION_ID, transaction.id)
        assertEquals("SBICO30XKbmEQdiaQpwbnfpYFW4lg1MxNDA", transaction.referenceId)
        assertEquals("6f4a4f15b2f942a8a85f986410e63bfb@draxisbank", transaction.payeeAddress)
        assertEquals("PAY", transaction.note)
        assertEquals("Paid to Rajikul Mondal", transaction.historyTitle)
    }

    @Test
    fun `history labels are consistent for outgoing and top up transactions`() {
        val outgoing = WalletTransaction(
            id = "outgoing",
            title = "UPI Payment made to Ajay",
            counterparty = "Ajay",
            amount = 12.0,
            dateTime = "1 January 2027, 1:00 PM",
            kind = TransactionKind.UPI_SENT,
            referenceId = "demo-ref"
        )
        val topUp = outgoing.copy(
            id = "top-up",
            counterparty = "Linked Bank Account",
            kind = TransactionKind.TOP_UP_SUCCESS
        )

        assertEquals("Paid to Ajay", outgoing.historyTitle)
        assertEquals("Wallet top-up successful", topUp.historyTitle)
        assertTrue(topUp.isCredit)
    }
}
