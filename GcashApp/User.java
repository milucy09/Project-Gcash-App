package GcashApp;

public class User {
    private String name;
    private String cellphoneNumber;
    private String pin;
    private double balance;

    public User(String name, String cellphoneNumber, String pin){
        this.name = name;
        this.cellphoneNumber = cellphoneNumber;
        this.pin = pin;
        this.balance = 0.0;
    }

    public String getName() {return name; }
    public String getCellphoneNumber() {return cellphoneNumber; }
    public String getPin() {return pin; }
    public double getBalance() {return balance; }
        
    public void setBalance(double balance) { this.balance = balance; }
}
