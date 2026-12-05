public class Request {
    private int accNum;
    private int amount;
    private String type;

    public Request(int accNum, int amount, String type) {
        this.accNum = accNum;
        this.amount = amount;
        this.type = type;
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
}