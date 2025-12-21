import java.util.Random;
import java.util.Scanner;

public class TurnBased {


    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random r = new Random();
        other misc = new other();

        boolean turn = false;
        boolean ifescaped = false;
        //Class Selections
        EntityStats Wizard = new EntityStats("Wizard ", 10.00, 200, 10, 3);
        EntityStats Knight = new EntityStats("Knight ", 10.00, 200, 10, 3);

        //Monsters encounters
        EntityStats goblin = new EntityStats("Goblin ", 8, 30, 3, 4);
        EntityStats Slime = new EntityStats("Slime ", 5, 50, 5, 4);

        EntityStats[] possibleEnemies = {goblin, Slime};
        int randomIndex = r.nextInt(possibleEnemies.length);

        EntityStats Currentenemy = possibleEnemies[randomIndex];

        EntityStats[] possibleCharacter = {Wizard, Knight};

        EntityStats Currentplayer = possibleCharacter[0];

        // Looping the game
        // Attack, run, block, Skills/techniques


        /*
        psedo welcome adventurer to the monster dungeon pick a class:



         */
        System.out.println("Welcome now pick your class");
        System.out.println("[W]izard, [K]night");
        System.out.print("Pick your Class: ");
        String classpick = s.nextLine().toUpperCase().trim();


        switch (classpick) {


            case "W":
                Currentplayer = possibleCharacter[0];
                break;
            case "K":
                Currentplayer = possibleCharacter[1];
                break;

            default:
                System.out.println("Please pick a class before starting (-_-).....");

                System.exit(0);
        }

        System.out.println("You Chosen: " + Currentplayer.Name());
        UI.space(); UI.pause(2020);

        //enemy encounter msg
        System.out.println(UI.RED + "You encountered a " + Currentenemy.Name() +"!" + UI.RESET);
        System.out.println(UI.RED + Currentenemy + UI.RESET);
        UI.space();




        while (true) {
            //Action tracker
            int Enemyaction = 0;

            // monster randomiser
            int randomencounter = r.nextInt(possibleEnemies.length);

            //random encounter
            if(ifescaped) {
                UI.pause(3000);
                System.out.println("Another enemy manage to spot you, a " + Currentenemy.Name() + " appears!\n");
            }

            System.out.println(UI.GREEN + Currentplayer + UI.RESET);
            System.out.println(UI.GREEN + "[A]ttack,[R]un, [B]lock, [S]kills" + UI.RESET);
            System.out.print(UI.GREEN + "Choose an action: " + UI.RESET);
            String choice = s.nextLine().toLowerCase();

            //Enemy action logic


            switch (choice.toUpperCase()) {
                case "A":
                    System.out.println("a die has been Cast!");
                    UI.rollDiceWithAnimation();
                    if (UI.rollDiceWithAnimation() == 6) {
                        System.out.println("Attack Successful!");
                        Currentenemy.getdamage(Currentplayer.atk());
                        System.out.println("You Dealt: " + "[" + Currentplayer.atk() + "]");
                        System.out.println("Enemy health remaining: " + "[" + Currentenemy.hp() + "]");
                        Enemyaction = 1;
                    } else {
                        System.out.println("Attack Missed!");
                        UI.space();
                        Enemyaction = 1;

                        Currentenemy = possibleEnemies[randomIndex];
                    }
                    break;
                case "R":

                    Currentenemy = possibleEnemies[randomencounter];
                    System.out.println(UI.RED + Currentenemy + UI.RESET);
                    UI.space();
                    System.out.println("You ran and managed to escape but...");
                    ifescaped = true;

                    break;
            }


            //Enemy-logic attacks sequence etc.
            if(Enemyaction == 1) {

                System.out.println("Your turn has ended");
                System.out.println(Currentenemy.Name() + " is about to attack!");
                System.out.println("a die has been Cast!");
                UI.rollDiceWithAnimation();

                if(UI.rollDiceWithAnimation() == 6) {
                    System.out.println("enemy attack hit");
                } // add miss and extra turn for player
            }  else {
                System.out.println(Currentenemy.Name() + " Has missed its attack!");

            }




        }
    }


}





