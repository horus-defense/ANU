public class Transaction {
    private int transactionNum;
    private int accNum;
    private int amount;
    private String type;
    private boolean reversed;

    public Transaction(int transactionNum, int accNum, int amount, String type) {
        this.transactionNum = transactionNum;
        this.accNum = accNum;
        this.amount = amount;
        this.type = type;
        reversed = false;
    }

    public int getTransactionNum() {
        return transactionNum;
    }

    public int getAccNum() {
        return accNum;
    }

    public int getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public boolean isReversed() {
        return reversed;
    }

    public void reverse() {
        reversed = true;
    }
}
