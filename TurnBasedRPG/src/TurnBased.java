import java.util.Random;
import java.util.Scanner;

public class TurnBased {


    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random r = new Random();


        boolean turn = false;
        boolean block = false;
        EntityStats player = new EntityStats("Wizard ", 10, 200, 10, 3);
        EntityStats goblin = new EntityStats("goblin ", 8, 30, 3, 4);
        EntityStats Slime = new EntityStats("Slime ", 5, 50, 5, 4);

        EntityStats[] possibleEnemies = {goblin, Slime};
        int randomIndex = r.nextInt(possibleEnemies.length);

        EntityStats Currentenemy = possibleEnemies[randomIndex];

    }
}
