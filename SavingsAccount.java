public class SavingsAccount extends Account {

    private double interestRate = 4.0;

    public SavingsAccount(int accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    public void addInterest() {
        double interest = (balance * interestRate) / 100;
        balance += interest;
        transactions.add(new Transaction("Interest Added", interest));
        System.out.println("Interest Added Successfully!");
    }
}
