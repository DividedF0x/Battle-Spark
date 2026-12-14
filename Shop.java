import java.util.ArrayList;

public class Shop {
    private ArrayList<Item> items;

    public Shop() {
        items = new ArrayList<>();
    }

    public ArrayList<Item> getItems() {
        return items;
    }

    public void addItem(Item item) {
        items.add(item);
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

        player.setSparks(player.getSparks() - item.getPrice());
        player.getInventory().addItem(item);
        items.remove(item);

        return true;
    }
}
