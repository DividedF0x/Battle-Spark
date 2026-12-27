public class PlayerClass {
    protected int health;
    protected int defense;
    protected int attack;
    protected int strength;
    protected String type;

    public PlayerClass(int health, int defense, int attack, int strength, String type) {
        this.health = health;
        this.defense = defense;
        this.attack = attack;
        this.strength = strength;
        this.type = type;
    }

    public int getHealth() {
        return health;
    }

    public int getDefense() {
        return defense;
    }

    public int getAttack() {
        return attack;
    }

    public int getStrength() {
        return strength;
    }

    public String getType() {
        return type;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public void setType(String type) {
        this.type = type;
    }
}
