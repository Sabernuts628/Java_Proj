import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
       Scanner s = new Scanner(System.in);

     String [] [] stud   = new  String [10] [10];


       System.out.print("Student name: ");
       String name = s.nextLine();

      System.out.print("Age: ");
        String Age = s.nextLine();

        System.out.print("Grade: ");
        String Grade = s.nextLine();

        System.out.println("--------------------------");


        while (true) {
          System.out.println(Age);
          s.nextLine();

        }

    }
}