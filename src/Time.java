import java.util.Scanner;

public class Time {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of seconds: ");
        int s = input.nextInt();
        int hours = s/3600;
        int minutes = (s-(hours*3600)) / 60;
        int seconds = (s-(hours*3600)) % 60;
        System.out.println(hours+" hours, "+minutes +" minutes, "+seconds+" seconds");
    }
}
