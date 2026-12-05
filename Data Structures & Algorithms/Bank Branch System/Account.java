public class Account {
    private int accNum;
    private String accHolderName;
    private int balance;

    public Account(int accNum, String accHolderName) {
        this.accHolderName = accHolderName;
        this.accNum = accNum;
        balance = 0;
    }

    public int getAccNum() {
        return accNum;
    }

    public int getBalance() {
        return balance;
    }

    public String getAccHolderName() {
        return accHolderName;
    }

    public boolean deposit(int amount) {
        if (amount > 0 && amount <= Integer.MAX_VALUE - balance) {
            balance = balance + amount;
            return true;
        }
        return false;
    }

    public boolean withdraw(int amount) {
        if (balance >= amount && amount > 0) {
            balance = balance - amount;
            return true;
        }
        return false;
    }


}
