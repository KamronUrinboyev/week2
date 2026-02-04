import java.util.Scanner;

public class Shipping {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the weight: ");
        double a = input.nextDouble();
        double b = 0;
        if(a>0 && a<=2){
            System.out.print("Cost: $5");
        }
        else if(a>2 && a<=10){
            System.out.print("Cost: $10");
        }
        else{
            b = ((a-10)*2)+10;
            System.out.print("Price: $"+b);
        }
    }
}
