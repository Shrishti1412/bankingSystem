import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SavingsAccount account = null;

        while (true) {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Add Interest");
            System.out.println("5. Show Balance");
            System.out.println("6. Show Transactions");
            System.out.println("7. Exit");
            System.out.print("Choose Option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    account = new SavingsAccount(accNo, name, balance);
                    System.out.println("Account Created Successfully!");
                    break;

                case 2:
                    if (account != null) {
                        System.out.print("Enter Deposit Amount: ");
                        double dep = sc.nextDouble();
                        account.deposit(dep);
                    } else {
                        System.out.println("Create Account First!");
                    }
                    break;

                case 3:
                    if (account != null) {
                        System.out.print("Enter Withdraw Amount: ");
                        double wit = sc.nextDouble();
                        account.withdraw(wit);
                    } else {
                        System.out.println("Create Account First!");
                    }
                    break;

                case 4:
                    if (account != null) {
                        account.addInterest();
                    } else {
                        System.out.println("Create Account First!");
                    }
                    break;

                case 5:
                    if (account != null) {
                        account.showBalance();
                    } else {
                        System.out.println("Create Account First!");
                    }
                    break;

                case 6:
                    if (account != null) {
                        account.showTransactions();
                    } else {
                        System.out.println("Create Account First!");
                    }
                    break;

                case 7:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}
