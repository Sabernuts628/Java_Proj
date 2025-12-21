public class EntityStats {
    private String name;
    private double attack;
    private double health;
    private double speed;
    private double defence;

    // array
    private String Moname;


    public EntityStats(String name, double attack, double health, double defence, double speed) {

        this.name = name;
        this.attack = attack;
        this.health = health;
        this.speed = speed;
        this.defence = defence;


    }

    @Override
    public String toString() {
        return name + "[HP: " + health + ", Atk: " + attack + ", Defence: " + defence + ", Speed: " + speed + "]";
    }


    public double hp() {
        return this.health;


    }

    public double atk() {

        return this.attack;


    }

    public double getdamage(double damage) {

        double finaldamage = damage;

         this.health -= finaldamage;
        if (finaldamage < 1) finaldamage = 1;

        return damage;

    }

    public double finalhealth() {

        if (this.health <= 0) {
            this.health = 0;
        }

        return this.health;

    }

    public String Name() {

        return this.name;

    }






}



