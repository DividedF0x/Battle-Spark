import java.util.HashMap;

public class Player {
    private int health;
    private int maxHealth;
    private int defense;
    private int attack;
    private int strength;
    private int level;
    private int sparks;
    private HashMap<String, Item> equipment = new HashMap<>();
    private Inventory inventory = new Inventory();
    private PlayerClass playerClass;

    public Player(int health, int maxHealth, int defense,
            int attack, int strength,
            int level, int sparks) {
        this.health = health;
        this.maxHealth = maxHealth;
        this.defense = defense;
        this.attack = attack;
        this.strength = strength;
        this.level = level;
        this.sparks = sparks;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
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

    public HashMap<String, Item> getEquipment() {
        return equipment;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public PlayerClass getPlayerClass() {
        return playerClass;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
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

    public void setEquipment(HashMap<String, Item> equipment) {
        this.equipment = equipment;
    }

    public void setPlayerClass(PlayerClass playerClass) {
        this.playerClass = playerClass;
    }

    public void equipItem(String slot, Item item) {
        // Slots are: weapon, armour
        if (!slot.equalsIgnoreCase("weapon") && !slot.equalsIgnoreCase("armour")) {
            throw new IllegalArgumentException("Invalid item slot: " + slot);
        }

        slot = slot.toLowerCase();
        Item oldItem = equipment.get(slot);

        if (oldItem != null) {
                attack -= oldItem.getAttack();
                strength -= oldItem.getStrength();
                health -= oldItem.getHealth();
                defense -= oldItem.getDefense();

                inventory.addItem(oldItem);
            }

            // equips item
            equipment.put(slot.toLowerCase(), item);

            attack += item.getAttack();
            strength += item.getStrength();
            health += item.getHealth();
            defense += item.getDefense();

            // removes item from inventory
            inventory.removeItem(item);

            IO.println("Equipped " + item.getName() + "!");

    }

    public void unequipItem(String slot) {
        equipment.remove(slot);
    }

    public void heal(int regenAmount) {
        health += regenAmount;

        if (health > maxHealth) {
            health = maxHealth;
        }
    }
}
