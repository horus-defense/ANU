public class TransactionLog {
    int capacity = 100;
    Transaction log[];
    int transactionCount;

    public TransactionLog() {
        log = new Transaction[capacity];
        transactionCount = 0;
    }

    public boolean isFull() {
        return transactionCount == capacity;
    }

    public boolean addTransaction(Transaction transaction) {
        if (isFull()) {
            return false;
        }
        log[transactionCount] = transaction;
        transactionCount++;
        return true;
    }

    public int count() {
        return transactionCount;
    }

    public int countReversed() {
        int reversedCount = 0;
        for (int i = 0; i < transactionCount; i++) {
            if (log[i].isReversed() == true) {
                reversedCount++;
            }
        }
        return reversedCount;
    }

    public void display() {
        if (transactionCount == 0) {
            System.out.println("There are no transactions");
            return;
        }

        for (int i = 0; i < transactionCount; i++) {
            System.out.println(log[i].getTransactionNum());
            System.out.println(log[i].getAccNum());
            System.out.println(log[i].getAmount());
            System.out.println(log[i].getType());
            if (log[i].isReversed()) {
                System.out.println("Status: Reversed");
            } else {
                System.out.println("Status: Completed");
            }
        }
    }

    public void searchByAccount(int accNum) {
        boolean found = false;

        for (int i = 0; i < transactionCount; i++) {
            if (log[i].getAccNum() == accNum) {
                found = true;
                System.out.println(log[i].getTransactionNum());
                System.out.println(log[i].getAccNum());
                System.out.println(log[i].getType());
                System.out.println(log[i].getAmount());

                if (log[i].isReversed()) {
                    System.out.println("Status: Reversed");
                } else {
                    System.out.println("Status: Completed");
                }
            }
        }

        if (found == false) {
            System.out.println("Not found");
        }
    }

    public void searchByTransaction(int transactionNum) {
        int left = 0;
        int right = transactionCount - 1;
        int compares = 0;

        while (left <= right) {
            compares++;
            int middle = (left + right) / 2;

            if (log[middle].getTransactionNum() == transactionNum) {
                System.out.println(log[middle].getTransactionNum());
                System.out.println(log[middle].getAccNum());
                System.out.println(log[middle].getType());
                System.out.println(log[middle].getAmount());
                if (log[middle].isReversed()) {
                    System.out.println("Status: Reversed");
                } else {
                    System.out.println("Status: Completed");
                }
                System.out.println("Comparisons: " + compares);
                return;
            } else if (transactionNum > log[middle].getTransactionNum()) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        System.out.println("Not found");
        System.out.println("Comparisons: " + compares);
    }

}
