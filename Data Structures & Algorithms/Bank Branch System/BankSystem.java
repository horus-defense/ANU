public class BankSystem {
    AccountList accounts;
    TellerQueue queue;
    UndoStack undoStack;
    TransactionLog transactionLog;
    int nextTransactionNum;

    public BankSystem() {
        accounts = new AccountList();
        queue = new TellerQueue();
        undoStack = new UndoStack();
        transactionLog = new TransactionLog();
        nextTransactionNum = 1001;
    }

    public int openAccount(String accHolderName) {
        if (accHolderName == null || accHolderName.isBlank()) {
            return -1;
        }
        return accounts.openAccount(accHolderName);
    }

    public String closeAccount(int accNum) {
        if (accounts.findAccount(accNum) == null) {
            return "Account Not found";
        }
        if (accounts.findAccount(accNum).getBalance() != 0) {
            return "Balance is not zero";
        }
        if (queue.contains(accNum)) {
            return "Customer is waiting in the line";
        }
        if (undoStack.contains(accNum)) {
            return "Account has a transaction that can be undone";
        }
        accounts.closeAccount(accNum);
        return "Account closed";
    }

    public void viewAccounts() {
        accounts.display();
    }

    public String joinTellerLine(int accNum, int amount, String type) {
        if (accounts.findAccount(accNum) == null) {
            return "Account not found";
        }
        if (amount == 0 || amount < 0) {
            return "The amount needs to be greater than 0";
        }
        if (!"Withdraw".equals(type) && !"Deposit".equals(type)) {
            return "Wrong Type of Operation";
        }
        if (queue.isFull()) {
            return "Queue is full";
        }
        queue.enqueue(new Request(accNum, amount, type));
        return "Position: " + queue.count();
    }

    public String serveNextCustomer() {
        if (queue.isEmpty()) {
            return "No customers waiting";
        }

        if (undoStack.isFull()) {
            return "Undo history is full";
        }

        if (transactionLog.isFull()) {
            return "Transaction log is full";
        }

        Request request = queue.dequeue();
        Account account = accounts.findAccount(request.getAccNum());

        int amount = request.getAmount();
        String type = request.getType();

        boolean passed;

        if ("Deposit".equals(type)) {
            passed = account.deposit(amount);
        } else {
            passed = account.withdraw(amount);
        }

        if (!passed) {
            return "Not Enough balance";
        }

        Transaction transaction = new Transaction(nextTransactionNum, request.getAccNum(), amount, type);
        undoStack.push(transaction);
        transactionLog.addTransaction(transaction);
        nextTransactionNum++;

        return "Transaction is successful" + " New balance is: " + account.getBalance() + " Transaction number: " + transaction.getTransactionNum();
    }

    public String undoLastTransaction() {
        if (undoStack.isEmpty()) {
            return "There are no transactions";
        }

        boolean passed;

        Transaction lastTrans = undoStack.peek();
        int acc = lastTrans.getAccNum();
        Account account = accounts.findAccount(acc);
        String type = lastTrans.getType();
        int amount = lastTrans.getAmount();

        if (type.equalsIgnoreCase("Withdraw")) {
            passed = account.deposit(amount);
        } else {
            passed = account.withdraw(amount);
        }

        if (!passed) {
            return "Undo failed";
        } else {
            undoStack.pop();
            lastTrans.reverse();
        }

        return "Transaction reversed: " + lastTrans.getTransactionNum()
                + "\nNew balance: " + account.getBalance();
    }

    public String checkBalance(int accNum) {
        Account account = accounts.findAccount(accNum);
        if (account == null) {
            return "Account not found";
        }
        return "Account Holder: " + account.getAccHolderName()
                + "\nBalance: " + account.getBalance();

    }

    public void findTransactionByAccount(int accNum) {
        transactionLog.searchByAccount(accNum);
    }

    public void findTransactionByNumber(int transactionNum) {
        transactionLog.searchByTransaction(transactionNum);
    }


    public String dashboard() {
        int accountCount = accounts.count();
        long totalMoney = accounts.totalBalance();
        int waitingCustomers = queue.count();
        int undoHistory = undoStack.count();
        int totalTransactions = transactionLog.count();
        int reversedTransactions = transactionLog.countReversed();

        Request frontRequest = queue.peek();
        Transaction topTransaction = undoStack.peek();

        String frontAccount;
        String topTrans;

        if (queue.isEmpty()) {
            frontAccount = "None";
        } else {
            frontAccount = String.valueOf(frontRequest.getAccNum());
        }

        if (undoStack.isEmpty()) {
            topTrans = "None";
        } else {
            topTrans = String.valueOf(topTransaction.getTransactionNum());
        }

        return "Number of accounts: " + accountCount
                + "\nTotal money: " + totalMoney
                + "\nCustomers waiting: " + waitingCustomers
                + "\nFront account: " + frontAccount
                + "\nUndo history size: " + undoHistory
                + "\nTop transaction: " + topTrans
                + "\nTotal transactions: " + totalTransactions
                + "\nReversed transactions: " + reversedTransactions;
    }
}
