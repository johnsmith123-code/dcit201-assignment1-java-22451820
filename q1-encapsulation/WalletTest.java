  // Name: Theophilus Yalley
// Student ID: 22451820
// Question 1: Encapsulation
  
  public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Kojo Mensah", "0559876543", "5678");

        System.out.println("Valid deposit: "
                + wallet1.deposit(4000));

        System.out.println("Invalid deposit: "
                + wallet1.deposit(-500));

        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));

        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 1000, "1234"));

        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(5000, "1234"));

        System.out.println("Daily limit exceeded: "
                + wallet1.withdraw(3500, "1234"));

        System.out.println("PIN changed: "
                + wallet1.changePin("1234", "4321"));

        try {
            MoMoWallet wallet3 = new MoMoWallet(
                    "Kofi Mensah", "1234567890", "1111");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        System.out.println("\nFinal Wallet Details:");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Ama transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Kojo transactions: "
                + wallet2.getTransactionCount());
    }
}