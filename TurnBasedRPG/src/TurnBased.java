import java.util.Random;
import java.util.Scanner;

public class TurnBased {


    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random r = new Random();
        Misc misc = new Misc();

        boolean turn = false;
        boolean block = false;
        EntityStats player = new EntityStats("Wizard ", 10, 200, 10, 3);
        EntityStats goblin = new EntityStats("goblin ", 8, 30, 3, 4);
        EntityStats Slime = new EntityStats("Slime ", 5, 50, 5, 4);

        EntityStats[] possibleEnemies = {goblin, Slime};
        int randomIndex = r.nextInt(possibleEnemies.length);

        EntityStats Currentenemy = possibleEnemies[randomIndex];


        System.out.print("A wild  " + Currentenemy.Name());
        System.out.println(" appears, prepare for battle!");
        System.out.println("Current Stats: " + Currentenemy );

        // Loop
        while (Currentenemy.hp() > 0) {


            //Currenenemy attack
            if (turn) {

                System.out.println((( Currentenemy.Name() + "is about to attack!")));

                try {
                    Thread.sleep(4500);  // 1000ms = 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (misc.Diceroll() == 2 || misc.Diceroll() == 3) {
                    System.out.println("Attacked missed!");
                    continue;
                }

                //Currentenemy attack
                if (block) {


                    System.out.println("Block Success!");
                    System.out.println("You have " + player.finalhealth() + "HP remaining" + " damage taken: 0");

                } else {
                    player.getdamage(Currentenemy.atk());

                    System.out.println("The attack landed!");
                    System.out.println("You have " + player.finalhealth() + "HP remaining" + " damage taken: " + Currentenemy.atk());
                    turn = false;
                }

            }

            System.out.println("\n " );
            System.out.println("[A]ttck, [B]lock, [R]un, [T]echniques, [S]tats ");
            System.out.print("Choose an action: ");
            String choice = s.nextLine();

            //ATTACK
            if (choice.equalsIgnoreCase("a")) {
                //Dice probability


                if (misc.Diceroll() == 3) {
                    System.out.println("The Attack Missed!");
                    System.out.println("Press Enter to continue.....");
                    s.nextLine();
                    continue;
                } else {

                    Currentenemy.getdamage(player.atk());
                    System.out.println("\n");
                    System.out.println(Currentenemy.Name() + " Attack sucess! " + Currentenemy.Name() + "Took " + "[" + player.atk() + "] Damage " + Currentenemy.Name() + "has " + Currentenemy.finalhealth() + "HP remaining.");
                    System.out.println("Turn Over! \n");
                    if (Currentenemy.finalhealth() <= 0) System.out.println(Currentenemy.Name() + " defeated!");
                    if (Currentenemy.finalhealth() <= 0) break;

                    turn = true;

                }

                        Currentenemy = possibleEnemies[randomIndex];
                    }
                    break;
                case "R":

                System.out.println("");
                if (misc.Diceroll() == 6) {
                    block = true;

                } else {
                    UI.green("Blocked Failed");
                }
                turn = true;

            }


            if (choice.equalsIgnoreCase("T")) {
                UI.divider();
                System.out.println("[Skill Menu]");
                System.out.println("[F]ireball");
                System.out.println("[S]hock");
                System.out.println("[R]ock Missile");
                System.out.print("Choose a skill art: ");
                UI.divider();

                String schoice = s.nextLine();
                if (schoice.equalsIgnoreCase("f")) {

                    Currentenemy.getdamage(player.atk() * 2);
                    System.out.println("The enemy burnt into a crisp " + Currentenemy.getdamage(player.atk() * 2) + " total damage!");
                }

            }
            if (choice.equalsIgnoreCase("S")) {
                System.out.println("Displaying stats now.....");
                UI.divider();
                UI.divider();

                try {
                    Thread.sleep(3000);  // 1000ms = 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("");
                System.out.println("Player stats: " + player + "\n "  );
                System.out.println("Enemy stats:   " + Currentenemy );

                System.out.println("****************************************************************************************");
            }


            if (choice.equalsIgnoreCase("R")) {


            }

            //print colors


        }
    }
}
