import java.util.ArrayList;

public class Shop {
    private ArrayList<Item> items;

    public Shop() {
        items = new ArrayList<>();
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public ArrayList<Item> getItems(String type) {
        ArrayList<Item> filteredItems = new ArrayList<>();

        for (Item item : items) {
            if (item.getType().equalsIgnoreCase(type)) {
                filteredItems.add(item);
            }
        }
        return filteredItems;
    }

    public void addItem(Item item) {
        if (item instanceof HealthPot || !hasItem(item.getName())) {
            items.add(item);
        } else {
            IO.println("Item is already in the shop!");
        }
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public boolean buyItem(Player player, Item item) {
        if (!items.contains(item)) {
            return false;
        }

        if (player.getSparks() < item.getPrice()) {
            return false;
        }
        if (player.getLevel() < item.getLevel()) {
            return false;
        }

        player.setSparks(player.getSparks() - item.getPrice());
        player.getInventory().addItem(item);

        if (!(item instanceof HealthPot)) {
            items.remove(item);
        }
        
        IO.println("Successfully purchased " + item.getName() + ".");
        return true;
    }

    public boolean hasItem(String itemName) {
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                return true;
            }
        }
        return false;
    }

}
