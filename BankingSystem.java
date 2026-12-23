
class BankAccount {
    private String customerName;
    private String accountNumber;
    private double balance;

    public BankAccount(String name, String accNo, double bal) {
        customerName = name;
        accountNumber = accNo;
        balance = bal;
    }

    public String getName() {
        return customerName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }
}

class UPI {
    private String upiPin;

    public UPI(String pin) {
        upiPin = pin;
    }

    public boolean verifyPin(String pin) {
        return upiPin.equals(pin);
    }

    public void transfer(BankAccount sender,
                         BankAccount receiver,
                         String pin,
                         double amount) {

        if (!verifyPin(pin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
            return;
        }

        if (amount <= 0) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid Amount");
            return;
        }

        if (sender.getBalance() < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance");
            return;
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        System.out.println("UPI Transaction Successful");
        System.out.println();
        System.out.println("Sender: " + sender.getName());
        System.out.println("Receiver: " + receiver.getName());
        System.out.println("Transferred Amount: " + (int)amount);
        System.out.println("Sender Balance: " + (int)sender.getBalance());
        System.out.println("Receiver Balance: " + (int)receiver.getBalance());
    }
}

class DebitCard {
    private String cardNumber;

    public DebitCard(String cardNo) {
        cardNumber = cardNo;
    }

    public void payment(BankAccount account, double amount) {
        if (amount > 0 && account.getBalance() >= amount) {
            account.withdraw(amount);
            System.out.println("Card Payment Successful");
            System.out.println("Remaining Balance: " +
                               (int)account.getBalance());
        } else {
            System.out.println("Card Payment Failed");
        }
    }
}

public class BankingSystem {
    public static void main(String[] args) {

        java.util.Scanner sc = new java.util.Scanner(System.in);

        String name1 = sc.nextLine();
        String acc1 = sc.nextLine();
        double bal1 = sc.nextDouble();
        String pin1 = sc.next();

        sc.nextLine();

        String name2 = sc.nextLine();
        String acc2 = sc.nextLine();
        double bal2 = sc.nextDouble();
        String pin2 = sc.next();

        String enteredPin = sc.next();
        double amount = sc.nextDouble();

        BankAccount b1 = new BankAccount(name1, acc1, bal1);
        BankAccount b2 = new BankAccount(name2, acc2, bal2);

        UPI upi = new UPI(pin1);

        upi.transfer(b1, b2, enteredPin, amount);

        sc.close();
    }
}
