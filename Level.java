public class Level extends Item {
   private int price;
   private int levelNum;

    public Level(int levelNum, int price) {
        this.price = price;
        this.levelNum = levelNum;
    }

    public int getPrice() {
        return price;
    }
    
    public int getLevelNum() {
        return levelNum;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setLevelNum(int levelNum) {
        this.levelNum = levelNum;
    }

    @Override
    public String toString() {
        return "Level: " + levelNum + " | Price: " + price + " Sparks";
    }
}
