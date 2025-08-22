import java.util.Scanner;

public class AccountTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("===== Banking =====");
        SavingsAccount sa1 = new SavingsAccount();
        sa1.name = "Banu";
        sa1.balance = 1000;
        sa1.interestRate = 0.03;

        sa1.displayCustomer(0);
        sa1.deposit(500);
        sa1.withdraw(700);
        sa1.calcInterest();

        System.out.println("");

        SavingsAccount sa2 = new SavingsAccount();
        sa2.name = "Haki";
        sa2.balance = 1000;
        sa2.interestRate = 0.03;

        sa2.displayCustomer(0);
        sa2.deposit(500);
        sa2.withdraw(700);
        sa2.calcInterest();

    }
}
