public class HealthPot extends Item {
    private int healthRegen;

    public HealthPot(String name, String description, int price, int healthRegen, int level) {
        super(name, description, price, "potion", level);
        this.healthRegen = healthRegen;
    }
    public int getRegen() {
        return healthRegen;
    }
}
