
import java.util.Random;

public class Enemy {
    private int health;
    private int attack;
    private int defense;
    private int strength;
    //private String enemyType;

    private final Random random = new Random();

    public Enemy(
            int minHealth, int maxHealth,
            int minAttack, int maxAttack,
            int minDefense, int maxDefense,
            int minStrength, int maxStrength) {
                this.health = random.nextInt(maxHealth - minHealth + 1) + minHealth;
                this.attack = random.nextInt(maxAttack - minAttack + 1) + minAttack;
                this.defense = random.nextInt(maxDefense - minDefense + 1) + minDefense;
                this.strength = random.nextInt(maxStrength - minStrength + 1) + minStrength;
    }

    public int getHealth() {
        return health;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getStrength() {
        return strength;
    }

    public void setHealth(int health) {
        this.health = health;
    }
}
