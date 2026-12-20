public class Weapon extends Item {
    private int attack;
    private int strength;

    public Weapon(String name, String description,
            int price, int attack, int strength, int level) {
        super(name, description, price, "weapon", level);
        this.attack = attack;
        this.strength = strength;
    }

    public int getAttack() {
        return attack;
    }

    public int getStrength() {
        return strength;
    }
}
