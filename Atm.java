package programming;

public class Atm {
    private double balance;
    private double depositAmount;
    private double withdrawAmount;

    public Atm() {
       
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    public double getdeposit() {
        return depositAmount;
    }

    public void setdeposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    public double getwithdraw() {
        return withdrawAmount;
    }

    public void setwithdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: " + amount);
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

}