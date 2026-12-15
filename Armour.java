public class Armour extends Item {
    private int health;
    private int defense;

    public Armour(String name, String description, int price, int health, int defense) {
        super(name, description, price, "armour");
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
