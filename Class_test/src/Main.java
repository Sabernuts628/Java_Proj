import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Math m = new Math();

        System.out.print("Enter number: " );
        int num1 = s.nextInt();

        System.out.print("Enter number: " );
        int num2 = s.nextInt();

     System.out.println( "result are: " +m.div(num1,num2));
    }
}