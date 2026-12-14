public class Item {
    protected String name;
    protected String description;
    protected String type;
    protected int price;

    public Item() {

    }

    public Item(String name, String description, String type, int price) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return description;
    }

    public String getType() {
        return type;
    }

    public int getPrice() {
        return price;
    }
}
