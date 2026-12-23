import java.util.Scanner;

class BankAccount {
    private String name;
    private String accountNumber;
    private double balance;

    public BankAccount(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

class UPI {
    private String pin;

    public UPI(String pin) {
        this.pin = pin;
    }

    public boolean verifyPIN(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public void transfer(BankAccount sender, BankAccount receiver,
                         String enteredPin, double amount) {

        if (!verifyPIN(enteredPin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
        }
        else if (amount <= 0) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid Amount");
        }
        else if (sender.getBalance() < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance");
        }
        else {
            sender.setBalance(sender.getBalance() - amount);
            receiver.setBalance(receiver.getBalance() + amount);

            System.out.println("UPI Transaction Successful");
            System.out.println("\nSender: " + sender.getName());
            System.out.println("Receiver: " + receiver.getName());
            System.out.println("Transferred Amount: " + (int)amount);
        }

        System.out.println("Sender Balance: " + (int)sender.getBalance());
        System.out.println("Receiver Balance: " + (int)receiver.getBalance());
    }
}

 class Bankacc  {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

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




 {
    
}
