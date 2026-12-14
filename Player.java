public class Player {
    int health;
    int defense;
    int attack;
    int strength;
    int level;
    int sparks;

    public Player(int health, int defense, int attack, int strength, int level, int sparks) {
        this.health = health;
        this.defense = defense;
        this.attack = attack;
        this.strength = strength;
        this.level = level;
        this.sparks = sparks;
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

    public int getLevel() {
        return level;
    }

    public int getSparks() {
        return sparks;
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

    public void setLevel(int level) {
        if (level >= 1 && level <= 20) {
            this.level = level;
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void setSparks(int sparks) {
        this.sparks = sparks;
    }
}
