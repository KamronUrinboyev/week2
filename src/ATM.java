import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int attempts = 0;
        int password = 3333;
        int a = 0;
        while(a !=password){
            if(attempts==3){
                System.out.print("Account locked");
                break;
            }
            System.out.println("Enter the password: ");
            a = input.nextInt();
            if(a==password) {
                System.out.print("Access Granted");
                break;
            }
            else if(a !=password){
                attempts += 1;
            }
        }
    }
}
