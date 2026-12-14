package encapsulation;

public class BankAccount {

  private String owner;
  private double balance;

  public BankAccount(String owner, double balance) {
    this.owner = owner;
    this.balance = balance;
  }

  public String getOwner() {
    return owner;
  }

  public double getBalance() {
    return balance;
  }

  public void deposit(double amount) {
    validateNonNegative(amount);
    balance += amount;
  }

  public void withdraw(double amount) {
    validateNonNegative(amount);
    balance -= amount;
  }

  private void validateNonNegative(double amount) {
    if (amount < 0) {
      throw new IllegalArgumentException("Amount cannot be negative");
    }
  }
}
