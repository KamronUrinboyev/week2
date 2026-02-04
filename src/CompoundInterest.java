import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = 1000;
        System.out.print("Enter number of years: ");
        int years = input.nextInt();
        for (int i = 1; i <= years; i++) {
            balance = balance + (balance * 0.05);
            System.out.print("\nYear "+i);
            System.out.printf(": %.2f", balance);
        }
    }
}
