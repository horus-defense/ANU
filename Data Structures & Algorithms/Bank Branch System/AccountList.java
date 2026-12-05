public class AccountList {
    AccountNode head = null;
    int nextAccNum = 5001;

    public int openAccount(String accHolderName) {
        Account account = new Account(nextAccNum, accHolderName);
        AccountNode newAccount = new AccountNode(account);
        if (head == null) {
            head = newAccount;
        } else {
            newAccount.next = head;
            head = newAccount;
        }
        nextAccNum++;
        return account.getAccNum();
    }

    public Account findAccount(int accNum) {
        AccountNode tmp = head;
        while (tmp != null && tmp.account.getAccNum() != accNum) {
            tmp = tmp.next;
        }
        if (tmp != null) {
            return tmp.account;
        }
        return null;
    }

    public void display() {
        AccountNode tmp = head;
        if (tmp == null) {
            System.out.println("There are no accounts");
            return;
        }
        while (tmp != null) {
            System.out.println("Account Holder: " + tmp.account.getAccHolderName());
            System.out.println("Account Number: " + tmp.account.getAccNum());
            System.out.println("Available Balance: " + tmp.account.getBalance());
            System.out.println("========================");
            tmp = tmp.next;
        }
    }

    public int count() {
        AccountNode tmp = head;
        int count = 0;
        while (tmp != null) {
            count++;
            tmp = tmp.next;
        }
        return count;
    }

    public int totalBalance() {
        AccountNode tmp = head;
        int totalBalance = 0;
        while (tmp != null) {
            totalBalance = totalBalance + tmp.account.getBalance();
            tmp = tmp.next;
        }
        return totalBalance;
    }

    public boolean closeAccount(int accNum) {
        if (head == null) {
            return false;
        } else if (head.account.getAccNum() == accNum) {
            head = head.next;
            return true;
        } else {
            AccountNode tmp = head;

            while (tmp.next != null && tmp.next.account.getAccNum() != accNum) {
                tmp = tmp.next;
            }

            if (tmp.next != null) {
                tmp.next = tmp.next.next;
                return true;
            }

            return false;
        }
    }
}
