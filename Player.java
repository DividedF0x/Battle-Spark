import java.util.HashMap;

public class Player {
    private int health;
    private int defense;
    private int attack;
    private int strength;
    private int level;
    private int sparks;
    private HashMap<String, Item> equipment = new HashMap<>();
    private Inventory inventory = new Inventory();

    public Player(int health, int defense,
            int attack, int strength,
            int level, int sparks,
            HashMap<String, Item> equipment) {
        this.health = health;
        this.defense = defense;
        this.attack = attack;
        this.strength = strength;
        this.level = level;
        this.sparks = sparks;
        this.equipment = equipment;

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

    public HashMap<String, Item> getEquipment() {
        return equipment;
    }

    public Inventory getInventory() {
        return inventory;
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

    public void setEquipment(HashMap<String, Item> equipment) {
        this.equipment = equipment;
    }

    public void equipItem(String slot, Item item) {
        // Slots are: weapon, armour
        if (slot.equalsIgnoreCase("weapon") || slot.equalsIgnoreCase("armour")) {
            equipment.put(slot, item);

            Item oldItem = equipment.get(slot);

            if (oldItem != null) {
                inventory.addItem(oldItem);
            }

            // equips item
            equipment.put(slot.toLowerCase(), item);

            // removes item from inventory
            inventory.removeItem(item);

            IO.println("Equipped " + item + "!");
        } else {
            throw new IllegalArgumentException("Invalid item slot: " + slot);
        }

    }

    public void unequipItem(String slot) {
        equipment.remove(slot);
    }

    public void heal(int regenAmount) {
        health += regenAmount;
        
        if (health > 100) {
            health = 100;
        }
    }
}
