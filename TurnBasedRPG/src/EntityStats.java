public class EntityStats {
    private String name;
    private int attack;
    private int health;
    private int speed;
    private int defence;

    // array
    private String Moname;


    public EntityStats(String name, int attack, int health, int defence, int speed) {

        this.name = name;
        this.attack = attack;
        this.health = health;
        this.speed = speed;
        this.defence = defence;


    }

    @Override
    public String toString() {
        return name + "[HP: " + health + ", Atk: " + attack + ", Def: " + defence + ", Speed: " + speed + "]";
    }


    public int hp() {
        return this.health;


    }

    public int atk() {

        return this.attack;


    }

    public int getdamage(int damage) {

        int finaldamage = damage;

         this.health -= finaldamage;
        if (finaldamage < 1) finaldamage = 1;

        return damage;

    }

    public int finalhealth() {

        if (this.health <= 0) {
            this.health = 0;
        }

        return this.health;

    }

    public String Name() {

        return this.name;

    }






}



