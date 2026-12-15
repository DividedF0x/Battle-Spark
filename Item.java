public class Item {
    protected String name;
    protected String description;
    protected int price;
    protected String type;

    public Item() {

    }

    public Item(String name, String description, int price, String type) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return description;
    }

    public int getPrice() {
        return price;
    }

    public String getType() {
        return type;
    }
}
