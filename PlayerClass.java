public class PlayerClass {
    /*
     * Class ideas:
     * - barbarian (strength based but less defense)
     * - knight (less strength but more defense)
     * - mage (uses mana to supercharge attacks, when out of mana vulnerable to
     * attacks)
     * - druid (summons creatures to battle using mana)
     */

    // All modifications are percentages! eg: +5% is 1.05 and -5% is 0.95
    private double healthMod;
    private double defenseMod;
    private double attackMod;
    private double strengthMod;
    private String type;
    private String description;

    public PlayerClass(double healthMod, double defenseMod, double attackMod, double strengthMod, String type,
            String description) {
        this.healthMod = healthMod;
        this.defenseMod = defenseMod;
        this.attackMod = attackMod;
        this.strengthMod = strengthMod;
        this.type = type;
        this.description = description;
    }

    public double getHealthMod() {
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

    public String getType() {
        return type;
    }

    public String getDesc() {
        return description;
    }

    public void setHealthMod(int healthMod) {
        this.healthMod = healthMod;
    }

    public void setDefenseMod(int defenseMod) {
        this.defenseMod = defenseMod;
    }

    public void setAttackMod(int attackMod) {
        this.attackMod = attackMod;
    }

    public void setStrengthMod(int strengthMod) {
        this.strengthMod = strengthMod;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return getType() + " | " + getDesc();
    }
}
