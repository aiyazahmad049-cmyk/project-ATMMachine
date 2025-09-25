import java.util.Scanner;

class ATM {
    float Balance;
    int PIN = 8292;
    Scanner sc = new Scanner(System.in); 
    public void Checkpin() {
        System.out.println("Enter your pin: ");
        int enteredpin = sc.nextInt();
        if (enteredpin == PIN) {
            menu();
        } else {
            System.out.println("Enter a valid pin ");
            Checkpin();
        }
    }

    public void menu() {
        while (true) {
            System.out.println("\nEnter your choice: ");
            System.out.println("1. Check A/C Balance ");
            System.out.println("2. Withdraw Money ");
            System.out.println("3. Deposit Money ");
            System.out.println("4. EXIT ");

            int opt = sc.nextInt();

            if (opt == 1) {
                CheckBalance();
            } else if (opt == 2) {
                WithdrawMoney();
            } else if (opt == 3) {
                DepositMoney();
            } else if (opt == 4) {
                System.out.println("Thank you! Exiting....");
                break; // exit loop
            } else {
                System.out.println("Enter a valid Choice ");
            }
        }
    }

    public void CheckBalance() {
        System.out.println("Balance: " + Balance);
    }

    public void WithdrawMoney() {
        System.out.println("Enter Amount to Withdraw: ");
        float Amount = sc.nextFloat();
        if (Amount > Balance) {
            System.out.println("Insufficient Balance ");
        } else {
            Balance -= Amount;
            System.out.println("Please collect your money");
        }
    }

    public void DepositMoney() {
        System.out.println("Enter the Amount: ");
        float Amount = sc.nextFloat();
        Balance = Balance + Amount;
        System.out.println("Money Deposited Successfully");
    }
}

public class ATMMachine1 {
    public static void main(String[] args) {
        ATM obj = new ATM();
        obj.Checkpin();
    }
}
