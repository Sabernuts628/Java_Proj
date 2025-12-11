import java.util.Locale;
import java.util.Scanner;
import java.util.Random;


public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random r = new Random();
        Boolean Playagain = true;


        while (Playagain) {

            int min = 1;
            int max = 50;
            int difficulty = 0;

            int rand = r.nextInt(max - min) + min;
            System.out.println("The Random Number: " + rand);


            int randomrange1 = 0;
            int randomrange2 = 0;
            System.out.println("Welcome to the random number guessing name!\n" + "You simply need to enter a number that is the same number generated computer\n" + "Good luck!");
            System.out.println("[1]Easy - 10 attempts , [2]Medium for 5 attempts, [3]Hard for 3 attempts");
            System.out.print("Select difficulty: ");
            int diff = s.nextInt();
            if (diff == 1) {
                difficulty = 10;
            } else if (diff == 2) {
                difficulty = 5;
            } else if (diff == 3) {
                difficulty = 3;
            }


            System.out.print("Enter number to start: ");
            int guess = s.nextInt();


            if (guess == rand) {
                System.out.println("Congrats you guess correctly!");

                System.out.println("GAME OVER TRY AGAIN?");
                System.out.print("Yes/No: ");
                String Choice = s.next().toLowerCase();
                System.out.println("\n\n");

                if (!Choice.equalsIgnoreCase("yes")) {
                    System.out.println("Thanks for playing!");
                }

            } else if (guess >= rand - 5 && guess < rand) {
                System.out.println("Your too low");

            } else if (guess <= rand + 5 && guess > rand) {
                System.out.println("Your too high");
            } else if (guess < rand - 5 || guess > rand + 5) {
                System.out.println("Wrong guess");
            }


        }
    }
}
