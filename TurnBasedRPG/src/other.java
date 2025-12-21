import java.util.Random;


public class other {
    Random r = new Random();


    public int Diceroll() {

        int dice = r.nextInt(6) +1;


        return dice;
    }




}
