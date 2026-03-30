object TransactionLogger {
    fun log(message: String) {
        println(message)
    }
}

class BankAccount(val accountNumber: String) {

    var balance = 0.0
        private set

    init {
        totalAccounts++
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            TransactionLogger.log("Deposit of $amount to account $accountNumber")
        } else {
            TransactionLogger.log("Invalid deposit amount for account $accountNumber")
        }
    }

    fun withdraw(amount: Double) {
        if (amount <= 0) {
            TransactionLogger.log("Invalid withdrawal amount for account $accountNumber")
        } else if (amount > balance) {
            TransactionLogger.log("Not enough balance on account $accountNumber")
        } else {
            balance -= amount
            TransactionLogger.log("Withdrawal of $amount from account $accountNumber")
        }
    }

    companion object {
        var totalAccounts = 0
    }
}

fun main() {
    val account1 = BankAccount("HR001")
    val account2 = BankAccount("HR002")

    account1.deposit(500.0)
    account1.withdraw(200.0)

    account2.deposit(1000.0)
    account2.withdraw(1200.0)
    account2.withdraw(300.0)

    println("Balance of account ${account1.accountNumber}: ${account1.balance}")
    println("Balance of account ${account2.accountNumber}: ${account2.balance}")
    println("Total created accounts: ${BankAccount.totalAccounts}")
}