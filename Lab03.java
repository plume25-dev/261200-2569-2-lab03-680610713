
public class Lab03 {
    public static void main(String[] args) {
        Character hero = new Character(100);
        System.out.println(hero.getHP());
        System.out.println(hero.runSpeed());

        Sword sword = new Sword(20);
        System.out.println(sword.damage());

        hero.attackedBy(sword);
        System.out.println(hero.getHP());

        Shield shield = new Shield(10);
        hero.equipShield(shield);
        hero.attackedBy(sword);
        System.out.println(hero.getHP());
        System.out.println(hero.runSpeed());

        hero.levelUp();
        System.out.println(hero.getHP());
    }
}