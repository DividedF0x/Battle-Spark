import java.util.ArrayList;
import java.util.Random;
import java.lang.Thread;

/* Issues
 - enemy health will sometimes be negative when killed
 - interacting with shop is broken and will interact w/ main menu instead
*/

/*
TODO: make purchase of items functional
TODO: make sure every option has a menu exit selection
TODO: tie everything together to be playable
TODO: polish and bugfix
*/

public class Combat {
    // base player stats
    public static Player player = new Player(50, 0, 10, 0, 1, 100, null);
    public static Shop shop = new Shop();

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            String userInput = IO.readln().toString();
            IO.println(
                    "As you step into the dungeon, you feel a sense of forboding wrapping around you. " +
                            "Will you manage to escape, or will you be lost to the cavernous labyrinth forever...");
            IO.println("Welcome to Battle Spark, a simple CLI RPG. Please view the menu below for commands.");
            showMenu();

            while (userInput != null) {
                userInput = IO.readln();
                if (userInput.equals("1")) {

                    showInstructions();
                    showMenu();

                } else if (userInput.equals("2")) {
                    IO.println("Entering the dungeon...");
                    try {
                        enemyEncounter();
                    } catch (InterruptedException e) {
                        IO.println(e);
                    }
                    if (player.getHealth() <= 0) {
                        exit = true;
                    }
                } else if (userInput.equals("3")) {
                    displayShop();
                } else if (userInput.equals("4")) {
                    boolean inventoryExit = false;
                    IO.println(
                            "1: Open inventory (equip gear and items)\n"
                                    + "2: View your stats (Equipped gear and stats)\n" +
                                    "3: Return to main menu");
                    while (!inventoryExit) {
                        userInput = IO.readln();
                        if (userInput.equals("1")) {

                        } else if (userInput.equals("2")) {
                            if (player.getEquipment() == null) {
                                IO.println(
                                        "You currently have no items equipped. Head to your inventory to equip some!");
                            } else {
                                IO.println(player.getEquipment());
                            }
                        } else if (userInput.equals("3")) {
                            showMenu();
                            inventoryExit = true;
                        } else {
                            IO.println("Invalid Input. Try again.");
                        }
                    }

                } else if (userInput.equals("5")) {
                    IO.println("Thanks for playing!");
                    exit = true;
                } else {
                    IO.println("Invalid Input. Try again.");
                }
            }

        }

    }

    public static Enemy determineEnemyStats(int playerLevel) {
        try {
            if (playerLevel <= 5) {
                return new Enemy(20, 40, 5, 10, 0, 0, 0, 0);
            } else if (playerLevel <= 10) {
                return new Enemy(40, 60, 10, 15, 0, 10, 0, 10);
            } else if (playerLevel <= 15) {
                return new Enemy(40, 60, 15, 20, 5, 15, 5, 15);
            } else if (playerLevel <= 20) {
                return new Enemy(60, 80, 20, 25, 10, 20, 10, 20);
            }

        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }

        return null;
    }

    public static void showMenu() {

        IO.println("1: Instructions\n2: Play Game\n3: Enter shop\n4: See stats\n5: Exit");
    }

    public static void showShopMenu() {
        IO.println("As you enter the shop, a kobold stares at you, and back to the goods laying on the table. " +
                "\nIts clear that these are whats left of previous adventurers. A sign says: 'Will trade items for sparks'.");
        IO.println(
                "\n1: Open level up menu\n2: View weapons for sale\n3: View armour for sale\n4: View items for sale\n5: Exit");
        IO.println("Current sparks: " + player.getSparks() + " sparks");
    }

    public static void showInstructions() {
        IO.println("Battle Spark is a text-based RPG that is played on a Command Line Interface (CLI).");
        IO.println(
                "Your goal is to reach level 20 and leave the dungeon. Along the way, you will battle enemies of various difficulties and improve your gear.");
        IO.println(
                "Each level up you will get stronger, and will have the opportunity to move further along in the dungeon to get closer to the exit. But beware! Enemies will become stronger too.");
        IO.println(
                "Do you think you have what it takes? Venture forth and prove yourself a worthy adventurer!");
    }

    public static void enemyAttack(Enemy enemy) {
        double enemyDamage = enemy.getAttack() * (1 + enemy.getStrength() / 100);
        double damageTaken = (enemyDamage * (1 + enemy.getStrength() / 100))
                * (1 - player.getDefense() / 100);
        int totalDamage = (int) Math.round(damageTaken);

        IO.println("The enemy attacks and deals " + totalDamage + " damage!");
        player.setHealth(player.getHealth() - totalDamage);
        IO.println("Your health is " + player.getHealth() + ".");

    }

    public static void playerAttack(Player player, Enemy enemy) {
        double playerDamage = player.getAttack() * (1 + player.getStrength() / 100);
        double damageDealt = (playerDamage * (1 + player.getStrength() / 100))
                * (1 - enemy.getDefense() / 100);
        int totalDamage = (int) Math.round(damageDealt);

        IO.println("You attack and deal " + totalDamage + " damage!");
        enemy.setHealth(Math.max(0, enemy.getHealth()) - totalDamage);
        IO.println("The enemies health is " + enemy.getHealth() + ".");
    }

    public static int calculateSparksEarned(int playerLevel) {
        Random random = new Random();
        int sparksEarned;
        try {
            if (playerLevel <= 5) {
                sparksEarned = random.nextInt(6) + 5;
                return sparksEarned;
            } else if (playerLevel <= 10) {
                sparksEarned = random.nextInt(6) + 10;
                return sparksEarned;
            } else if (playerLevel <= 15) {
                sparksEarned = random.nextInt(11) + 15;
            } else if (playerLevel <= 20) {
                sparksEarned = random.nextInt(16) + 20;
                return sparksEarned;
            }
        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }
        return 0;
    }

    public static void enemyEncounter() throws InterruptedException {
        String[] enemyTypes = { "bat", "goblin", "orc", "kobold", "spider", "slime", "undead" };
        Random random = new Random();
        int index = random.nextInt(enemyTypes.length);
        String randomEnemy = enemyTypes[index];
        int whoGoesFirst = random.nextInt(2);
        Enemy enemy = determineEnemyStats(player.getLevel());
        int sparksEarned = calculateSparksEarned(player.getLevel());

        IO.println("A wild " + randomEnemy + " appeared! Ready your weapon!");
        IO.println("The " + randomEnemy + " has " + enemy.getHealth() + " health and " + enemy.getAttack()
                + " attack.");

        if (whoGoesFirst == 0) {
            IO.println("You have an advantage over the enemy and go first!");
        } else if (whoGoesFirst == 1) {
            IO.println("The enemy has advantage and goes first!");
        } else {
            throw new IllegalArgumentException(
                    "The variable 'whoGoesFirst' must have a value of either 0 or 1.");
        }
        while (enemy.getHealth() > 0 && player.getHealth() > 0) {
            if (whoGoesFirst == 0) {
                playerAttack(player, enemy);
                Thread.sleep(200);

                if (enemy.getHealth() <= 0) {
                    IO.println("The " + randomEnemy + " has been slain! You feel its life force flow into you and gain "
                            + sparksEarned + " sparks.");
                    player.setSparks(player.getSparks() + sparksEarned);
                    break;
                }
                enemyAttack(enemy);
                Thread.sleep(200);

            } else if (whoGoesFirst == 1) {
                enemyAttack(enemy);
                Thread.sleep(200);

                if (player.getHealth() > 0) {
                    playerAttack(player, enemy);
                }
                Thread.sleep(200);
            } else {
                throw new IllegalArgumentException(
                        "The variable 'whoGoesFirst' must have a value of either 0 or 1.");
            }
            if (player.getHealth() <= 0) {
                IO.println("Your health reached zero! Game over.");
                break;
            }
        }

    }

    public static void initializeShop() {
        shop.addItem(new Weapon("Basic Sword", "A beaten up piece of junk. Still better than nothing." +
                "\n+5 att and +5 str.", 50, 5, 5, 1));
        shop.addItem(new Weapon("Steel Sword", "This sword has lost its luster, but it works just fine." +
                "\n+10 att and +10 str.", 100, 10, 10, 5));
        shop.addItem(new Weapon("Titanium Sword",
                "A shiny sword with a blade that can cut through anything." +
                        "\n+15 att and +15 str.",
                150, 15, 15, 10));
        shop.addItem(new Weapon("Spark Alloy Sword",
                "This weapon glistens with lost souls and holds immense power." +
                        "\n+20 att and +20 str.",
                200, 20, 20, 15));

        shop.addItem(new Armour("Basic Armour", "A rusted chestplate. Still better than nothing." +
                "+20 hp and +5 def.", 50, 20, 5, 1));
        shop.addItem(new Armour("Leather Armour",
                "The leather has seen better days, but it works just fine." +
                        "\n+40 hp and +10 def.",
                100, 40, 10, 5));
        shop.addItem(new Armour("Titanium Armour",
                "A shining beauty that can tank even the hardest of hits." +
                        "\n+60 hp and +15 def.",
                150, 60, 15, 10));
        shop.addItem(new Armour("Spark Alloy Armour",
                "This armour glistens with lost souls and holds immense power." +
                        "\n+80 hp and +20 def.",
                200, 80, 20, 15));

        shop.addItem(new HealthPot("Small Health Potion", "A small vial filled with red liquid." +
                "\nRestores 20 hp.", 20, 20, 1));
        shop.addItem(new HealthPot("Medium Health Potion", "A small bottle filled with red liquid." +
                "\nRestores 30 hp.", 30, 30, 5));
        shop.addItem(new HealthPot("Medium Health Potion", "A large bottle filled with red liquid." +
                "\nRestores 50 hp.", 50, 50, 10));
        shop.addItem(new HealthPot("Giant Health Potion", "A giant bottle filled with red liquid." +
                "\nRestores 70 hp.", 60, 70, 15));

    }

    public static int calculateLevelPrice(int levelNum) {
        int startingPrice = 50;
        int priceIncrease = 30;

        // formula for calculating linear price increase
        return startingPrice + (levelNum - 2) * priceIncrease;
    }

    public static void displayWeapons() {
        ArrayList<Item> weapons = shop.getItems("weapon");
        int selection;
        boolean exit = false;
        String exitCondition = Integer.toString(weapons.size() + 1);

        for (int i = 0; i < weapons.size(); i++) {
            IO.println((i + 1) + ": " + weapons.get(i));
        }
        IO.println((weapons.size() + 1) + ": Exit");

        while (!exit) {
            String input = IO.readln();
            try {
                selection = Integer.parseInt(input) - 1;
            } catch (NumberFormatException e) {
                IO.println(e.getMessage());
                return;
            }

            if (input.equals(exitCondition)) {
                exit = true;
                return;
            }

            if (selection < 0 || selection > weapons.size()) {
                IO.println("Invalid selection!");
                continue;
            }

            Item selectedItem = weapons.get(selection);

            if (weapons.get(selection).getPrice() > player.getSparks()) {
                IO.println("Not enough sparks!");
                continue;
            }

            if (input.equals(exitCondition)) {
                exit = true;
                return;
            }

            if (weapons.get(selection).getLevel() > player.getLevel()) {
                IO.println("Your level is too low to purchase this weapon!");
                continue;
            }

            boolean purchase = shop.buyItem(player, selectedItem);

            if (!purchase) {
                IO.println("Purchase failed. This could be an issue with spark or level requirements.");
            }

        }

    }

    public static void displayArmours() {
        ArrayList<Item> armours = shop.getItems("armour");
        int selection;
        boolean exit = false;
        String exitCondition = Integer.toString(armours.size() + 1);

        for (int i = 0; i < armours.size(); i++) {
            IO.println((i + 1) + ": " + armours.get(i));
        }
        IO.println((armours.size() + 1) + ": Exit");

        while (!exit) {
            String input = IO.readln();
            try {
                selection = Integer.parseInt(input) - 1;
            } catch (NumberFormatException e) {
                IO.println(e.getMessage());
                return;
            }

            if (input.equals(exitCondition)) {
                exit = true;
                return;
            }

            if (selection < 0 || selection > armours.size()) {
                IO.println("Invalid selection!");
                continue;
            }

            Item selectedItem = armours.get(selection);

            if (armours.get(selection).getPrice() > player.getSparks()) {
                IO.println("Not enough sparks!");
                continue;
            }

            if (input.equals(exitCondition)) {
                exit = true;
                return;
            }

            if (armours.get(selection).getLevel() > player.getLevel()) {
                IO.println("Your level is too low to purchase this armour!");
                continue;
            }

            boolean purchase = shop.buyItem(player, selectedItem);

            if (!purchase) {
                IO.println("Purchase failed. This could be an issue with spark or level requirements.");
            }

        }
    }

    public static void displayItems() {
        ArrayList<Item> items = shop.getItems("potion");
        int selection;
        boolean exit = false;
        String exitCondition = Integer.toString(items.size() + 1);

        for (int i = 0; i < items.size(); i++) {
            IO.println((i + 1) + ": " + items.get(i));
        }
        IO.println((items.size() + 1) + ": Exit");

        while (!exit) {
            String input = IO.readln();
            try {
                selection = Integer.parseInt(input) - 1;
            } catch (NumberFormatException e) {
                IO.println(e.getMessage());
                return;
            }

            if (input.equals(exitCondition)) {
                exit = true;
                return;
            }

            if (selection < 0 || selection > items.size()) {
                IO.println("Invalid selection!");
                continue;
            }

            Item selectedItem = items.get(selection);

            if (items.get(selection).getPrice() > player.getSparks()) {
                IO.println("Not enough sparks!");
                continue;
            }

            if (items.get(selection).getLevel() > player.getLevel()) {
                IO.println("Your level is too low to purchase this potion!");
                continue;
            }

            boolean purchase = shop.buyItem(player, selectedItem);

            if (!purchase) {
                IO.println("Purchase failed. This could be an issue with spark or level requirements.");
            }
        }
    }

    public static void displayLevelUp() {
        int currentLevel = player.getLevel();

        if (currentLevel >= 20) {
            IO.println("You have reached the maximum level!");
            return;
        }

        Level level = new Level(currentLevel + 1, calculateLevelPrice(currentLevel + 1));

        IO.println(level);
        IO.println("1: Purchase level" + "\n2: Return to shop");
    }

    public static void displayInventory() {
        Inventory inventory = player.getInventory();
        if (inventory.getSize() <= 0) {
            IO.println(
                    "You currently have no items in your inventory. Head to the shop to buy some!");
        } else {
            IO.println(inventory);
            for (int i = 0; i < inventory.getSize(); i++) {
                IO.println((i + 1) + ": " + inventory.getItem(i));
            }
            IO.println((inventory.getSize() + 1) + ": Exit");
        }
    }

    public static void purchaseLevel() {
        int currentLevel = player.getLevel();

        if (currentLevel >= 20) {
            IO.println("Maximum level reached!");
            return;
        }

        int nextLevel = currentLevel + 1;
        int price = calculateLevelPrice(nextLevel);

        if (player.getSparks() >= price) {
            player.setSparks(player.getSparks() - price);
            player.setLevel(nextLevel);

            IO.println("You purchased level " + nextLevel + "!");
        } else {
            IO.println("Not enough sparks!");
        }
    }

    public static void levelUpShopDisplay() {
        boolean exit = false;

        while (!exit) {
            displayLevelUp();

            if (player.getLevel() >= 20) {
                break;
            }

            String input = IO.readln();

            if (input.equals("1")) {
                purchaseLevel();
            } else if (input.equals("2")) {
                exit = true;
            } else {
                IO.println("Not a valid input!");
            }
        }
    }

    public static void displayShop() {
        boolean shopExit = false;
        initializeShop();

        while (!shopExit) {
            showShopMenu();
            String input = IO.readln();

            if (input.equals("1")) {
                levelUpShopDisplay();
            } else if (input.equals("2")) {
                displayWeapons();
            } else if (input.equals("3")) {
                displayArmours();
            } else if (input.equals("4")) {
                displayItems();
            } else if (input.equals("5")) {
                showMenu();
                shopExit = true;
            } else {
                IO.println("Invalid Input. Try again.");
            }
        }
    }
}