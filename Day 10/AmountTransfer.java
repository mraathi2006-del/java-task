
import java.util.Scanner;

class BankAccount {

    String name, bank, ifsc;
    long account;
    double balance;

    BankAccount(String name, String bank, String ifsc,
                long account, double balance) {

        this.name = name;
        this.bank = bank;
        this.ifsc = ifsc;
        this.account = account;
        this.balance = balance;
    }

    void transferAmount(BankAccount receiver, double amount) {

        if (amount > 0 && balance >= amount) {

            balance = balance - amount;
            receiver.balance = receiver.balance + amount;

            System.out.println("\nTransfer Successful!");
            System.out.println("Sender Balance: " + balance);
            System.out.println("Receiver Balance: " + receiver.balance);

        } else {
            System.out.println("Insufficient Balance or Invalid Amount!");
        }
    }
}

public class AmountTransfer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final String CustomerPin = "1234";

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (pin.equals(CustomerPin)) {

            System.out.println("PIN Verified!");

            System.out.print("Enter Sender Name: ");
            String sName = sc.nextLine();

            System.out.print("Enter Sender Bank Name: ");
            String sBank = sc.nextLine();

            System.out.print("Enter Sender IFSC Code: ");
            String sIfsc = sc.nextLine();

            System.out.print("Enter Sender Account Number: ");
            long sAccount = sc.nextLong();

            System.out.print("Enter Sender Balance: ");
            double sBalance = sc.nextDouble();

            sc.nextLine();

            System.out.print("Enter Receiver Name: ");
            String rName = sc.nextLine();

            System.out.print("Enter Receiver Bank Name: ");
            String rBank = sc.nextLine();

            System.out.print("Enter Receiver IFSC Code: ");
            String rIfsc = sc.nextLine();

            System.out.print("Enter Receiver Account Number: ");
            long rAccount = sc.nextLong();

            System.out.print("Enter Receiver Balance: ");
            double rBalance = sc.nextDouble();

            BankAccount sender = new BankAccount(
                sName, sBank, sIfsc, sAccount, sBalance
            );

            BankAccount receiver = new BankAccount(
                rName, rBank, rIfsc, rAccount, rBalance
            );

            System.out.print("Enter Transfer Amount: ");
            double amount = sc.nextDouble();

            sender.transferAmount(receiver, amount);

        } else {
            System.out.println("Invalid PIN!");
        }

        sc.close();
    }
}
