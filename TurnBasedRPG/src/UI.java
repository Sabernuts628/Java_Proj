import java.util.Random;

public class UI {
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";





    public static void green(String msg) {

        System.out.println(GREEN + msg);

    }


    public static void red(String msg) {
        System.out.println(RED + msg);

    }


    public static void divider() {

        System.out.print("********************************************");
    }






    Random r = new Random();


    public int Diceroll() {

        int dice = r.nextInt(6) +1;


        return dice;
    }

}
