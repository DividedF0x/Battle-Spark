public class Weapon extends Item {
    private int attack;
    private int strength;

    public Weapon(String name, String description, 
        String type, int price, int attack, int strength) {
            this.name = name;
            this.description = description;
            this.type = type;
            this.price = price;
            this.attack = attack;
            this.strength = strength;
    }

    public int getAttack() {
        return attack;
    }
    
    public int getStrength() {
        return strength;
    }
}
