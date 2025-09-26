public class BankAcc {
  private int accountNumber;
  private int balance;
  private int bankCode;
  private Human owner;
  private Bank bankName;
  
  public BankAcc(Human owner, int accountNumber, int balance, Bank bankName) {
    this.accountNumber = accountNumber;
    this.balance = balance;
    this.owner = owner;
    this.bankName = bankName;
    addToBank();
  }

  public Boolean isInDebt() {
    return balance < 0;
  }
  public void addToBank() {
    bankName.addAccount(accountNumber, owner, balance);
  }
}
