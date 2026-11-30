public class Character {
    private int level;
    private double hp, mana;
    private final double baseRunSpeed;
    private Sword sword;
    private Shield shield;


    public Character(double baseRunSpeed) {
        this.baseRunSpeed = baseRunSpeed;
        this.level = 1;
        this.hp = maxHP();
        this.mana = maxMana();
    }


    public double maxHP() {
        return 100 + 10 * level;
    }


    public double maxMana() {
        return 50 + 2 * level;
    }


    public void levelUp() {
        level++;
        hp = maxHP();
        mana = maxMana();
    }


    public int getLevel() {
        return level;
    }


    public double getHP() {
        return hp;
    }


    public double getMana() {
        return mana;
    }


    public void equipSword(Sword s) {
        this.sword = s;
    }

    public void unequipSword() {
        this.sword = null;
    }


    public void equipShield(Shield s) {
        this.shield = s;
    }


    public void unequipShield() {
        this.shield = null;
    }


    public double runSpeed() {
        double speed = baseRunSpeed * (0.1 + 0.03 * level);
        if (sword != null) {
            speed -= sword.runSpeedReduction(baseRunSpeed);
        }
        if (shield != null) {
            speed -= shield.runSpeedReduction(baseRunSpeed);
        }
        return Math.max(0, speed);
    }

    public void attackedBy(Sword attacker) {
        double dmg = attacker.damage();
        if (shield != null) {
            dmg -= shield.defense();
        }
        dmg = Math.max(0, dmg);
        hp = Math.max(0, hp - dmg);
    }
}