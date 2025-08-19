package GcashApp;

public class Transaction {
    private String fromCell;
    private String toCell;
    private double amount;

    public Transaction(String fromCell, String toCell, double amount) {
        this.fromCell = fromCell;
        this.toCell = toCell;
        this.amount = amount;
    }

    public String toString() {
        return "From: " + fromCell + " → To: " + toCell + " | Amount: ₱" + amount;
    }
}

