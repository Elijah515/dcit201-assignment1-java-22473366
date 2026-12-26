// Name: Asamoah Elijah Adofo
// Student ID: 22473366
// Question: 1
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    //Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
    // Validate phone number and pin   
    if (!phoneNumber.matches("0\\d{9}")) {
        throw new IllegalArgumentException("Invalid phone number");
        }

    if (!pin.matches("\\d{4}")) {
        throw new IllegalArgumentException("PIN must contain exactly 4 digits");
    }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }
    //Methods
    public boolean deposit(double amount){
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return false;
        }
        balance += amount;
        transactionCount++; 
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            System.out.println("Incorrect PIN.");
            return false;
        }
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("Daily withdrawal limit exceeded.");
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null) {
            System.out.println("Recipient wallet cannot be null.");
            return false;
        }
        if (to == this) {
            System.out.println("Cannot transfer to the same wallet.");
            return false;
        }
        if (withdraw(amount, pin)) {
            to.deposit(amount);
                return true;
            } else {
                return false;
            }
        }
    
    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            System.out.println("Incorrect old PIN.");
            return false;
        }
        if (!newPin.matches("\\d{4}")) {
            System.out.println("PIN must contain exactly 4 digits.");
            return false;
        }
        this.pin = newPin;
        return true;
    }
    //Getters
    public String getOwnerName() {
        return ownerName;
    }   
    public String getPhoneNumber() {
        return phoneNumber;
    }   
    public double getBalance() {
        return balance;
    }
    public int getTransactionCount() {
        return transactionCount;
    }
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }
    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS "+ String.format("%.2f", balance);
    }
}