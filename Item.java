public class Item {
    protected String name;
    protected String description;
    protected int price;
    protected String type;
    protected int level;

    public Item() {

    }

    public Item(String name, String description, int price, String type, int level) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.type = type;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return description;
    }

    public int getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getAttack() {
        return 0;
    }

    public int getStrength() {
        return 0;
    }

    public int getHealth() {
        return 0;
    }

    public int getDefense() {
        return 0;
    }

    @Override
    public String toString() {
        return getName() + " | " + getDesc() + " | "
                + getPrice() + " sparks.\nRequired level: " + getLevel();
    }
}
