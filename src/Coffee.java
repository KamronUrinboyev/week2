import java.util.Scanner;

public class Coffee {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of cappuccinos: ");
        double c = input.nextDouble();
        System.out.println("Enter the number of muffins: ");
        double m = input.nextDouble();
        double total = (c*4.50)+(m*3.00)+(((c*4.50)+(m*3.00))*0.08)+5.00;
        System.out.printf("Total = %.2f", total);
    }
}
