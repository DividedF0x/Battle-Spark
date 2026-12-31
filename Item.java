public class Item {
    protected String name;
    protected String description;
    protected int price;
    protected String type;
    protected int level;

    // These would be if i wanted to add percentage modifiers to items instead of flat bonuses
    /*protected double healthMod = 1.0;
    protected double defenseMod = 1.0;
    protected double attackMod = 1.0;
    protected double strengthMod = 1.0;*/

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

    /*public double getHealthMod() {
        return healthMod;
    }

    public double getDefenseMod() {
        return defenseMod;
    }

    public double getAttackMod() {
        return attackMod;
    }

    public double getStrengthMod() {
        return strengthMod;
    }
*/
    @Override
    public String toString() {
        return getName() + " | " + getDesc() + " | "
                + getPrice() + " sparks.\nRequired level: " + getLevel();
    }
}
