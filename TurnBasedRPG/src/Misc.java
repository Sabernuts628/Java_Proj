import java.util.Random;
import java.util.Random.*;


public class Misc {
    Random r = new Random();


    public int Diceroll() {

        int dice = r.nextInt(6) +1;


        return dice;
    }


}
