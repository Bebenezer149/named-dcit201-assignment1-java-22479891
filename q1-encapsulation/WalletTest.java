// Name: Ebenezer Baidoo | Student ID: 22479891 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0209876543", "4321");

        System.out.println("Valid deposit: " + ama.deposit(7000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer: " + ama.transfer(kojo, 500, "1234"));
        System.out.println("More than balance: " + ama.withdraw(6000, "1234"));
        System.out.println("Breaks daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "2468"));

        try {
            new MoMoWallet("Bad Number", "241234567", "1111");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid phone caught: " + error.getMessage());
        }

        System.out.println(ama);
        System.out.println(kojo);
    }
}
