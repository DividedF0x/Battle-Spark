import java.util.HashMap;

public class Player {
    private int baseHealth;
    private int baseMaxHealth;
    private int baseDefense;
    private int baseAttack;
    private int baseStrength;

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

    public int getBaseMaxHealth() {
        return baseMaxHealth;
    }

    public int getBaseHealth() {
        return baseHealth;
    }

    public int getBaseDefense() {
        return baseDefense;
    }

    public int getBaseAttack() {
        return baseAttack;
    }

    public int getBaseStrength() {
        return baseStrength;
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

    public void setBaseMaxHealth(int BaseMaxHealth) {
        this.baseMaxHealth= maxHealth;
    }

    public void setBaseHealth(int baseHealth) {
        this.baseHealth = baseHealth;
    }

    public void setBaseDefense(int baseDefense) {
        this.baseDefense = baseDefense;
    }

    public void setBaseAttack(int baseAttack) {
        this.baseAttack = baseAttack;
    }

    public void setBaseStrength(int baseStrength) {
        this.baseStrength = baseStrength;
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
        /*
         * if (!slot.equalsIgnoreCase("weapon") && !slot.equalsIgnoreCase("armour")) {
         * throw new IllegalArgumentException("Invalid item slot: " + slot);
         * }
         * 
         * slot = slot.toLowerCase();
         * Item oldItem = equipment.get(slot);
         * 
         * if (oldItem != null) {
         * attack -= oldItem.getAttack();
         * strength -= oldItem.getStrength();
         * health -= oldItem.getHealth();
         * defense -= oldItem.getDefense();
         * 
         * inventory.addItem(oldItem);
         * }
         * 
         * // equips item
         * equipment.put(slot.toLowerCase(), item);
         * 
         * attack += item.getAttack();
         * strength += item.getStrength();
         * health += item.getHealth();
         * defense += item.getDefense();
         * 
         * // removes item from inventory
         * inventory.removeItem(item);
         * 
         * IO.println("Equipped " + item.getName() + "!");
         */

        if (slot.equalsIgnoreCase("weapon") || slot.equalsIgnoreCase("armour")) {
            equipment.put(slot.toLowerCase(), item);
            updateStats();
            inventory.removeItem(item);

            IO.println("Equipped " + item.getName() + "!");
        }

    }

    public void unequipItem(String slot) {
        equipment.remove(slot);
        updateStats();
    }

    public void heal(int regenAmount) {
        health += regenAmount;

        if (health > maxHealth) {
            health = maxHealth;
        }
    }

    public void updateStats() {
        int healthBonus = 0;
        int defenseBonus = 0;
        int attackBonus = 0;
        int strengthBonus = 0;

        for (Item item : equipment.values()) {
            if (item != null) {
                healthBonus += item.getHealth();
                defenseBonus += item.getDefense();
                attackBonus += item.getAttack();
                strengthBonus += item.getStrength();
            }
        }

        if (playerClass == null) {
            health = baseHealth;
            maxHealth = baseMaxHealth;
            defense = baseDefense;
            attack = baseAttack;
            strength = baseStrength;
        } else {
            health = (int) ((baseHealth + healthBonus) * playerClass.getHealthMod());
            maxHealth = (int) ((baseMaxHealth + healthBonus) * playerClass.getHealthMod());
            defense = (int) ((baseDefense + defenseBonus) * playerClass.getDefenseMod());
            attack = (int) ((baseAttack + attackBonus) * playerClass.getAttackMod());
            strength = (int) ((baseStrength + strengthBonus) * playerClass.getStrengthMod());
        }
        health = Math.min(health, maxHealth);
    }
  
    public void increaseHealth(int amount) {
        baseHealth += amount;
        updateStats();
    }

    public void increaseMaxHealth(int amount) {
        baseMaxHealth += amount;
        updateStats();
    }

    public void increaseDefense(int amount) {
        baseDefense += amount;
        updateStats();
    }

    public void increaseAttack(int amount) {
        baseAttack += amount;
        updateStats();
    }

    public void increaseStrength(int amount) {
        baseStrength += amount;
        updateStats();
    }

    public void changeClass(PlayerClass newClass) {
        if (playerClass != null) {
            health = (int) (baseHealth / playerClass.getHealthMod());
            maxHealth = (int) (baseMaxHealth / playerClass.getHealthMod());
            defense = (int) (baseDefense / playerClass.getDefenseMod());
            attack = (int) (baseAttack / playerClass.getAttackMod());
            strength = (int) (baseStrength / playerClass.getStrengthMod());
        }

        playerClass = newClass;
        updateStats();

    }
}
