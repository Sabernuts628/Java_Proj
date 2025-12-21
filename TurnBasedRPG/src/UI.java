import java.time.Duration;
import java.util.Random;

public class UI  {
    Random r = new Random();



    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";
    public static final String RESET = "\u001B[0m";

    public static void green(String msg) {

        System.out.println(GREEN + msg);

    }


    public static void red(String msg) {
        System.out.println(RED + msg);

    }


    public static void divider() {

        System.out.print("********************************************");
    }

    public static int dice() {
        Random rand = new Random();
        int dice = rand.nextInt(6) + 1;
     return  dice;
    }

    public static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ignored) {}
    }

    public static int rollDiceWithAnimation() {
        final boolean[] running = { true };

        Thread spinner = new Thread(() -> {
            String[] frames = { "|", "/", "-", "\\" };
            int i = 0;

            while (running[0]) {
                System.out.print("\rRolling dice... " + frames[i++ % frames.length]);
                System.out.flush();

                try {
                    Thread.sleep(100);
                } catch (InterruptedException ignored) {}
            }
        });

        spinner.start();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException ignored) {}

        running[0] = false;

        try {
            spinner.join();
        } catch (InterruptedException ignored) {}

        int result = UI.dice();
        System.out.print("\rDice result: " + result + "        \n");
        return result;
    }


    public static void space(){

        System.out.println("\n");

    }


    }


