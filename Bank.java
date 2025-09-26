import java.util.ArrayList;
public class Bank {
  public String bankCode;
  private String name;
  private ArrayList<Integer> accounts = new ArrayList<>();
  private ArrayList<Human> clients = new ArrayList<>();
  private ArrayList<Integer> balances = new ArrayList<>();
  public Bank(String bankCode, String name) {
    this.bankCode = bankCode;
    this.name = name;
  }

  public int getTotalBalance() {
    int totalBalance = 0;
    for(int i = 0; i < balances.size(); i++) {
      totalBalance += balances.get(i);
    }
    return totalBalance;
  }
  public int getClientCount() {
    return clients.size();
  }
  public void addAccount(int account, Human client, int balance) {
    accounts.add(account);
    clients.add(client);
    balances.add(balance);
  }
}
