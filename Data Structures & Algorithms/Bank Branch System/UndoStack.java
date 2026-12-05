public class UndoStack {
    int capacity = 20;
    Transaction S[];
    int top;

    public UndoStack() {
        S = new Transaction[capacity];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == S.length - 1;
    }

    public boolean push(Transaction transaction) {
        if (isFull()) {
            return false;
        }
        top++;
        S[top] = transaction;
        return true;
    }

    public Transaction pop() {
        if (isEmpty()) {
            return null;
        }
        Transaction reversedTransaction = S[top];
        top--;
        return reversedTransaction;
    }

    public Transaction peek() {
        if(isEmpty()) {
            return null;
        }
        return S[top];
    }

    public int count() {
        return top + 1;
    }

    public boolean contains(int accNum) {
        for (int i = 0; i <= top; i++) {
            if (S[i].getAccNum() == accNum) {
                return true;
            }
        }
        return false;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("There are no transactions");
            return;
        }

        for (int i = top; i >= 0; i--) {
            System.out.println(S[i].getTransactionNum());
            System.out.println(S[i].getAccNum());
            System.out.println(S[i].getType());
            System.out.println(S[i].getAmount());
        }
    }

}
