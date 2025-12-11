import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner s = new Scanner(System.in);

       int gnumber = 20;

       String [] difficulties = {"easy","medium","hard"};
       System.out.println("Welcome to the number Guessing Game! \n" +
               "Im thinking of a number between 1 and 100.\n"
       + "You have a number of chances to guess the correct number\n");

       System.out.print("Please enter the diffuculty level: \n"
       +   "1. Easy (10 chances)\n"
       +   "2. Medium (5 chances)\n"
       +    "3. Hard (3 chances)\n");

         System.out.print("\nEnter your choice: ");
         int choice = s.nextInt();


         if ( choice >=1 && choice <= 3) {
             String selected = difficulties [choice -1];
             System.out.println("Great! You have selected the " + selected + " difficulty level.");
         } else {
             System.out.println("Invalid Choice! Please select a number between 1 and 3");
             s.close();
             return;
         }
          if ( choice == 1) {
              choice = 10;
          } else if (choice == 2){
              choice =5;
          } else {
              choice = 3;
          }




        System.out.println("Let's start the game!\n");

         for(int i = 0; i < choice;i++) {
             System.out.print("Enter your guess: ");
             int guess = s.nextInt();
             int counter = 0;

             if(guess == gnumber) {
                 System.out.println("Congratulations you guessed the correct number in");
             } else {
                 System.out.println("wrong guess!");
             }
         }

    }
}