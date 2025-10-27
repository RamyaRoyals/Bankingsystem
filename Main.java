import java.util.*;


class Transaction {
    Date date;
    String type;   
    double amount;
    double balanceAfter;

    Transaction(String type, double amount, double balanceAfter) {
        this.date = new Date();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    @Override
    public String toString() {
        return date + " | " + type + " | " + amount + " | Balance: " + balanceAfter;
    }
}

class BankAccount {
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected List<Transaction> transactions;


    public BankAccount(String accountNumber, String accountHolder) {
        this(accountNumber, accountHolder, 0.0);
    }

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add(new Transaction("Deposit", amount, balance));
            System.out.println("✅ " + amount + " deposited successfully!");
        } else {
            System.out.println("❌ Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", amount, balance));
            System.out.println("✅ " + amount + " withdrawn successfully!");
        } else {
            System.out.println("❌ Insufficient balance!");
        }
    }

    public void displayAccountDetails() {
        System.out.println("\n=== Account Details ===");
        System.out.println("Holder Name: " + accountHolder);
        System.out.println("Account No: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public void showTransactionHistory() {
        System.out.println("\n=== Transaction History ===");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }
}


class SavingsAccount extends BankAccount {
    private double interestRate = 5.0; 
    private static final double MIN_BALANCE = 1000.0;

    public SavingsAccount(String accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount < MIN_BALANCE) {
            System.out.println("❌ Cannot withdraw below minimum balance of ₹" + MIN_BALANCE);
        } else {
            super.withdraw(amount);
        }
    }

    public void addInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        transactions.add(new Transaction("Interest Added", interest, balance));
        System.out.println("💰 Interest added: " + interest);
    }

}class BankSystem {
    private Map<String, BankAccount> accounts = new HashMap<>();

    public void createAccount(String accNo, String holder, double balance) {
        if (!accounts.containsKey(accNo)) {
            BankAccount acc = new SavingsAccount(accNo, holder, balance);
            accounts.put(accNo, acc);
            System.out.println("🎉 Account created successfully!");
        } else {
            System.out.println("❌ Account already exists!");
        }
    }

    public BankAccount getAccount(String accNo) {
        return accounts.get(accNo);
    }

    public void showAllAccounts() {
        System.out.println("\n=== All Bank Accounts ===");
        for (BankAccount acc : accounts.values()) {
            acc.displayAccountDetails();
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankSystem bank = new BankSystem();

        while (true) {
            System.out.println("\n======= BANK MENU =======");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Balance");
            System.out.println("5. Show Transaction History");
            System.out.println("6. Show All Accounts");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.next();
                    System.out.print("Enter Account Holder: ");
                    String holder = sc.next();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();
                    bank.createAccount(accNo, holder, bal);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.next();
                    BankAccount acc1 = bank.getAccount(accNo);
                    if (acc1 != null) {
                        System.out.print("Enter Amount to Deposit: ");
                        double amt = sc.nextDouble();
                        acc1.deposit(amt);
                    } else System.out.println("❌ Account not found!");
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.next();
                    BankAccount acc2 = bank.getAccount(accNo);
                    if (acc2 != null) {
                        System.out.print("Enter Amount to Withdraw: ");
                        double amt = sc.nextDouble();
                        acc2.withdraw(amt);
                    } else System.out.println("❌ Account not found!");
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.next();
                    BankAccount acc3 = bank.getAccount(accNo);
                    if (acc3 != null) acc3.displayAccountDetails();
                    else System.out.println("❌ Account not found!");
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accNo = sc.next();
                    BankAccount acc4 = bank.getAccount(accNo);
                    if (acc4 != null) acc4.showTransactionHistory();
                    else System.out.println("❌ Account not found!");
                    break;

                case 6:
                    bank.showAllAccounts();
                    break;

                case 7:
                    System.out.println("👋 Thank you for using our bank!");
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
