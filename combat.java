import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.lang.Thread;

// TODO: make sure class mods are affecting base stats, not current

public class Combat {
    // base player stats
    public static Player player = new Player(100, 100, 0, 0, 0, 1, 25);
    public static Shop shop = new Shop();
    public static PlayerClass barbarian = new PlayerClass(0.9, 0.9, 1.1, 1.1, "barbarian",
            "A strength based class. You trade defense for extra power.\n-10% hp\n-10% def\n+10% att\n+10% str");
    public static PlayerClass knight = new PlayerClass(1.1, 1.1, 0.9, 0.9, "knight",
            "A defense based class. You trade strength for extra toughness.\n+10% hp\n+10% def\n-10% att\n -10% str");

    public static void main(String[] args) {
        boolean exit = false;
        IO.println("Before you begin, it is recommended that you choose a class!\n");
        selectClass();
        IO.println(
                "As you step into the dungeon, you feel a sense of forboding wrapping around you. " +
                        "Will you manage to escape, or will you be lost to the cavernous labyrinth forever...");
        IO.println("Welcome to Battle Spark, a simple CLI RPG. Please view the menu below for commands.");
        showMenu();

        while (!exit) {
            String userInput = IO.readln();

            if (userInput == null) {
                IO.println("Input cannot be null!");
                continue;
            }

            if (userInput.equals("1")) {
                showInstructions();
            } else if (userInput.equals("2")) {
                IO.println("Entering the dungeon...");
                try {
                    enemyEncounter();
                } catch (InterruptedException e) {
                    IO.println(e);
                }
                if (player.getHealth() <= 0) {
                    exit = true;
                } else if (player.getLevel() >= 20) {
                    IO.println(
                            "Congratulations! You have reached level 20 and have managed to escape from the dungeon.");
                    exit = true;
                } else {
                    showMenu();
                }
            } else if (userInput.equals("3")) {
                displayShop();
            } else if (userInput.equals("4")) {
                boolean inventoryExit = false;

                while (!inventoryExit) {
                    IO.println(
                            "1: Open inventory (equip gear and items)\n"
                                    + "2: View your stats (Equipped gear and stats)\n" +
                                    "3: Change class\n" + "4: Return to main menu");

                    userInput = IO.readln();
                    if (userInput.equals("1")) {
                        displayInventory();
                    } else if (userInput.equals("2")) {
                        displayEquipment();
                    } else if (userInput.equals("3")) {
                        selectClass();
                    } else if (userInput.equals("4")) {
                        inventoryExit = true;
                    } else {
                        IO.println("Invalid Input. Try again.");
                    }
                }
                showMenu();
            } else if (userInput.equals("5")) {
                IO.println("Thanks for playing!");
                exit = true;
                return;
            } else {
                IO.println("Invalid Input. Try again.");
                continue;
            }
        }

    }

    public static Enemy determineEnemyStats(int playerLevel) {
        try {
            if (playerLevel <= 5) {
                return new Enemy(15, 25, 5, 10, 0, 0, 0, 0);
            } else if (playerLevel <= 10) {
                return new Enemy(25, 40, 10, 15, 0, 10, 0, 10);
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
                "Each level up you will get stronger, and will have the opportunity to move further along in the dungeon to get closer to the exit. But beware! Enemies will become stronger every five levels.");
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
                sparksEarned = random.nextInt(16) + 5;
                return sparksEarned;
            } else if (playerLevel <= 10) {
                sparksEarned = random.nextInt(16) + 10;
                return sparksEarned;
            } else if (playerLevel <= 15) {
                sparksEarned = random.nextInt(21) + 15;
            } else if (playerLevel <= 20) {
                sparksEarned = random.nextInt(26) + 20;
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
                if (isEnemyDefeated(randomEnemy, enemy, sparksEarned)) {
                    break;
                }
                enemyAttack(enemy);
                Thread.sleep(200);

            } else {
                enemyAttack(enemy);
                Thread.sleep(200);

                if (player.getHealth() > 0) {
                    playerAttack(player, enemy);
                }
                Thread.sleep(200);
                if (isEnemyDefeated(randomEnemy, enemy, sparksEarned)) {
                    break;
                }
            }
            if (player.getHealth() <= 0) {
                IO.println("Your health reached zero! Game over.");
                break;
            }
        }

    }

    public static boolean isEnemyDefeated(String randomEnemy, Enemy enemy, int sparksEarned) {
        if (enemy.getHealth() <= 0) {
            IO.println("The " + randomEnemy + " has been slain! You feel its life force flow into you and gain "
                    + sparksEarned + " sparks.");
            player.setSparks(player.getSparks() + sparksEarned);
            return true;
        }
        return false;
    }

    public static void initializeShop() {
        shop.addItem(new Weapon("Basic Sword", "A beaten up piece of junk. Still better than nothing." +
                "\n+5 att and +5 str.", 25, 5, 5, 1));
        shop.addItem(new Weapon("Steel Sword", "This sword has lost its luster, but it works just fine." +
                "\n+10 att and +10 str.", 50, 10, 10, 5));
        shop.addItem(new Weapon("Titanium Sword",
                "A shiny sword with a blade that can cut through anything." +
                        "\n+15 att and +15 str.",
                100, 15, 15, 10));
        shop.addItem(new Weapon("Spark Alloy Sword",
                "This weapon glistens with lost souls and holds immense power." +
                        "\n+20 att and +20 str.",
                150, 20, 20, 15));

        shop.addItem(new Armour("Basic Armour", "A rusted chestplate. Still better than nothing." +
                "+20 hp and +5 def.", 25, 20, 5, 1));
        shop.addItem(new Armour("Leather Armour",
                "The leather has seen better days, but it works just fine." +
                        "\n+40 hp and +10 def.",
                50, 40, 10, 5));
        shop.addItem(new Armour("Titanium Armour",
                "A shining beauty that can tank even the hardest of hits." +
                        "\n+60 hp and +15 def.",
                100, 60, 15, 10));
        shop.addItem(new Armour("Spark Alloy Armour",
                "This armour glistens with lost souls and holds immense power." +
                        "\n+80 hp and +20 def.",
                150, 80, 20, 15));

        shop.addItem(new HealthPot("Small Health Potion", "A small vial filled with red liquid." +
                "\nRestores 40 hp.", 10, 40, 1));
        shop.addItem(new HealthPot("Medium Health Potion", "A small bottle filled with red liquid." +
                "\nRestores 60 hp.", 20, 60, 5));
        shop.addItem(new HealthPot("Large Health Potion", "A large bottle filled with red liquid." +
                "\nRestores 100 hp.", 40, 100, 10));
        shop.addItem(new HealthPot("Giant Health Potion", "A giant bottle filled with red liquid." +
                "\nRestores 140 hp.", 50, 140, 15));

    }

    public static int calculateLevelPrice(int levelNum) {
        int startingPrice = 25;
        int priceIncrease = 25;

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
        int selection;
        boolean exit = false;
        String exitCondition = Integer.toString(inventory.getSize() + 1);
        int inventorySize = inventory.getSize();

        for (int i = 0; i < inventorySize; i++) {
            IO.println((i + 1) + ": " + inventory.getItem(i));
        }
        IO.println((inventorySize + 1) + ": Exit");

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

            if (inventorySize <= 0) {
                IO.println(
                        "You currently have no items in your inventory. Head to the shop to buy some!");
                continue;
            }

            if (selection == inventorySize) {
                return;
            }

            if (selection < 0 || selection >= inventorySize) {
                IO.println("Invalid selection!");
                continue;
            }

            Item selectedItem = inventory.getItem(selection);

            try {
                if (!(selectedItem instanceof HealthPot)) {
                    player.equipItem(selectedItem.getType(), selectedItem);
                } else if (selectedItem instanceof HealthPot potion) {
                    player.heal(potion.getRegen());

                    inventory.removeItem(selectedItem);

                    IO.println("You used a " + potion.getName() + " and healed " + potion.getRegen() + " health!" +
                            " You now have " + player.getHealth() + " health.");
                }
            } catch (IllegalArgumentException e) {
                IO.println("You cannot equip this item!");
            }
        }
    }

    public static void displayEquipment() {
        HashMap<String, Item> equipment = player.getEquipment();

        if (equipment != null && !equipment.isEmpty()) {
            for (String slot : equipment.keySet()) {
                IO.println(slot + ": " + equipment.get(slot));
            }
        } else {
            IO.println(
                    "You currently have no items equipped. Head to your inventory to equip some!");
        }
        IO.println();
        if (player.getPlayerClass() != null) {
            IO.println(player.getPlayerClass().getType());
        } else {
            IO.println("You currently have no class selected.");
        }
        IO.println("Health: " + player.getHealth());
        IO.println("Defense: " + player.getDefense());
        IO.println("Attack: " + player.getAttack());
        IO.println("Strength: " + player.getStrength());
        IO.println("Sparks: " + player.getSparks());
        IO.println("1: Exit");

        while (true) {
            String input = IO.readln();

            if (input.equals("1")) {
                return;
            }
            IO.println("Invalid input. Enter 1 to exit.");

        }

    }

    public static void purchaseLevel() {
        int currentLevel = player.getLevel();
        double statIncreaseModifier = 1.05; // percentage increase in stats: 5%

        if (currentLevel >= 20) {
            IO.println("Maximum level reached!");
            return;
        }

        int nextLevel = currentLevel + 1;
        int price = calculateLevelPrice(nextLevel);
        

        if (player.getSparks() >= price) {
            int newMaxHealth = (int) Math.round(player.getBaseMaxHealth() * statIncreaseModifier);
            int newAttack = (int) Math.round(player.getBaseAttack() * statIncreaseModifier);

            player.setBaseMaxHealth(newMaxHealth);
            player.setBaseAttack(newAttack);

            player.setSparks(player.getSparks() - price);
            player.setLevel(nextLevel);

            player.updateStats();

            IO.println("You purchased level " + nextLevel + "!");
            IO.println("Your health increased by 5% and is now " + player.getMaxHealth() + "." +
                    "\nYour attack increased by 5% and is now " + player.getAttack());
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

    public static void displayClassOptions() {
        IO.println("1: " + barbarian.toString());
        IO.println("2: " + knight.toString());
        IO.println("3: I don't want to choose a class. Now let me fight!");
    }

    public static void selectClass() {
        displayClassOptions();
        String userInput = IO.readln();

        if (userInput.equals("1")) {
            player.changeClass(barbarian);
            IO.println("You chose the " + player.getPlayerClass().getType() + " class.\n");
        } else if (userInput.equals("2")) {
            player.changeClass(knight);
            IO.println("You chose the " + player.getPlayerClass().getType() + " class.\n");
        } else if (userInput.equals("3")) {
            return;
        }

    }

    /*
     * public static void calculateClassStatMods() {
     * int newHealth = (int) Math.round(player.getHealth() *
     * player.getPlayerClass().getHealthMod());
     * int newDefense = (int) Math.round(player.getDefense() *
     * player.getPlayerClass().getDefenseMod());
     * int newAttack = (int) Math.round(player.getAttack() *
     * player.getPlayerClass().getAttackMod());
     * int newStrength = (int) Math.round(player.getStrength() *
     * player.getPlayerClass().getStrengthMod());
     * 
     * player.setMaxHealth(newHealth);
     * player.setDefense(newDefense);
     * player.setAttack(newAttack);
     * player.setStrength(newStrength);
     * 
     * }
     */
}