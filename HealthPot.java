public class HealthPot extends Item {
    private int healthRegen;

    public HealthPot(String name, String description, int price, int healthRegen) {
        super(name, description, price, "potion");
        this.healthRegen = healthRegen;
    }
    public int getRegen() {
        return healthRegen;
    }
}
