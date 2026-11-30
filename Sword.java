public class Sword {
    private final double baseDamage;
    private int level;

    public Sword(double baseDamage) {
        this.baseDamage = baseDamage;
        this.level = 1;
    }


    public void levelUp() {
        level++;
    }


    public int getLevel() {
        return level;
    }


    public double damage() {
        return baseDamage * (1 + 0.1 * level);
    }



    public double runSpeedReduction(double r) {
        return r * (0.1 + 0.04 * level);
    }
}