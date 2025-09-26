public class Main {
  public static void main(String[] args) {
    Bank fio = new Bank("111", "Fio");
    Human novak = new Human("Zdenek", "Novak", 20);
    Human more = new Human("More", "Nevim", 22);
    BankAcc prvni = new BankAcc(novak, 1, -100, fio);
    BankAcc druhy = new BankAcc(more, 2, 1000, fio);
    System.out.println(fio.getClientCount());
    System.out.println(fio.getTotalBalance());
    System.out.println(prvni.isInDebt());
    System.out.println(druhy.isInDebt());
  }
}
