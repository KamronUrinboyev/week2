import java.util.Scanner;

public class Ticket {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int a = input.nextInt();
        if(a>0 && a<=12){
            System.out.print("Price: $7");
        }
        else if(a>=13 && a<=17){
            System.out.print("Price: $10");
        }
        else if(a>=18 && a<=64){
            System.out.print("Price: $15");
        }
        else{
            System.out.print("Price: $10");
        }
    }
}
