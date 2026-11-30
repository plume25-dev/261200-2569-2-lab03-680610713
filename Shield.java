
public class Shield {
    private final double baseDefense;
    private int level;

    public Shield(double baseDefense) {
        this.baseDefense = baseDefense;
        this.level = 1;
    }
    public void levelUp() {
        level++;
    }
    public int getLevel() {
        return level;
    }

    public double defense() {
        return baseDefense * (1 + 0.05 * level);
    }
    public double runSpeedReduction(double r) {
        return r * (0.1 + 0.08 * level);
    }
}
