import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank("My Bank");

        Customer c1 = new Customer(1, "Uali Kylyshbek", "Astana");
        Customer c2 = new Customer(2, "Sultan Sansyzbaev", "Almaty");

        bank.openAccount(c1, 15000);
        bank.openAccount(c2, 3500);

        int choice;
        do {
            System.out.println("1. Show accounts");
            System.out.println("2. Find account");
            System.out.println("3. Filter by balance");
            System.out.println("4. Sort by balance");
            System.out.println("0. Exit");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    for (Account a : bank.getAccounts())
                        System.out.println(a);
                    break;

                case 2:
                    System.out.print("Account number: ");
                    System.out.println(bank.findAccount(scanner.next()));
                    break;

                case 3:
                    System.out.print("Min balance: ");
                    List<Account> list = bank.filterByBalance(scanner.nextDouble());
                    for (Account a : list) System.out.println(a);
                    break;

                case 4:
                    bank.sortByBalance();
                    System.out.println("Sorted");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }
}

