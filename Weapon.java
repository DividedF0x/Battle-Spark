public class Weapon extends Item {
    private int attack;
    private int strength;

    public Weapon(String name, String description,
            int price, int attack, int strength, int level) {
        super(name, description, price, "weapon", level);
        this.attack = attack;
        this.strength = strength;
    }

    @Override
    public int getAttack() {
        return attack;
    }


    @Override
    public int getStrength() {
        return strength;
    }
}
