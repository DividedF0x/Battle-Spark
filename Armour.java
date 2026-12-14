public class Armour extends Item {
    private int health;
    private int defense;

    public Armour(String name, String description, String type, int price, int health, int defense) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.price = price;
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
