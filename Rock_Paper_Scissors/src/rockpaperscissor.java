import java.util.Scanner;
import java.util.Random;

public class rockpaperscissor {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random r = new Random();
        int min = 1;
        int max = 3;
        String computerchoice = "";
        String humanchoice = "";
        System.out.println("\n");
        System.out.println("Welcome to a game of Rock Paper Scissors!");
        System.out.println("type [1]rock , [2]paper , [3]scissors to start ");
        System.out.print("Choose a number hand: ");

        int hand = s.nextInt();
        int rnumber = r.nextInt(max - min + 1) + min;


        if (hand == 1) {
            humanchoice = "rock";
        } else if (hand == 2) {
            humanchoice = "paper";

        } else if (hand == 3) {
            humanchoice = "scissors";
        }

        if (hand > 1 || hand < 3) {
            System.out.println("\n[PLAYER] -  choose " + humanchoice + "!\n");
        } else {
            System.out.println("Enter numbers between 1-3 only");
            System.exit(0);
        }


        if (rnumber == 1) {
            computerchoice = "rock";
        } else if (rnumber == 2) {
            computerchoice = "paper";

        } else if (rnumber == 3) {
            computerchoice = "scissors";
        }
        System.out.println("[COMPUTER] - choose " + computerchoice + "!\n");


        if (hand == rnumber) {
            System.out.println("Its a tie!");

        } else if((hand == 1 && rnumber == 3) ||
                (hand == 2 && rnumber == 1) ||
                (hand == 3 && rnumber == 2)) {
            System.out.println("You win!");
        } else {
            System.out.println(computerchoice + " beats " + humanchoice);
            System.out.println("\nYou lose!");
        }

    }
}
