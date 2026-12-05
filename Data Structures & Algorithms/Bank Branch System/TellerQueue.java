public class TellerQueue {
    private int capacity = 3;
    private Request[] Q;
    private int front;
    private int rear;

    public TellerQueue() {
        Q = new Request[capacity + 1];
        front = 0;
        rear = 0;
    }

    public boolean isEmpty() {
        return front == rear;
    }

    public boolean isFull() {
        return (rear + 1) % Q.length == front;
    }

    public boolean enqueue(Request request) {
        if (isFull()) {
            return false;
        }

        Q[rear] = request;
        rear = (rear + 1) % Q.length;
        return true;
    }

    public Request dequeue() {
        if (isEmpty()) {
            return null;
        }

        Request request = Q[front];
        Q[front] = null;
        front = (front + 1) % Q.length;
        return request;
    }

    public Request peek() {
        if (isEmpty()) {
            return null;
        }

        return Q[front];
    }

    public int count() {
        return (Q.length + rear - front) % Q.length;
    }

    public boolean contains(int accNum) {
        int i = front;

        while (i != rear) {
            if (Q[i].getAccNum() == accNum) {
                return true;
            }

            i = (i + 1) % Q.length;
        }

        return false;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("No customers waiting");
            return;
        }

        int i = front;

        while (i != rear) {
            System.out.println("Account Number: " + Q[i].getAccNum());
            System.out.println("Request Type: " + Q[i].getType());
            System.out.println("Amount: " + Q[i].getAmount());
            System.out.println("========================");

            i = (i + 1) % Q.length;
        }
    }
}