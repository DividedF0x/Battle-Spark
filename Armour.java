public class Armour extends Item {
    private int health;
    private int defense;

    public Armour(String name, String description, int price, int health, int defense, int level) {
        super(name, description, price, "armour", level);
        this.health = health;
        this.defense = defense;
    }

    public int getHealth() {
        return health;
    }

    public int getDefense() {
        return defense;
    }
}
