import java.util.Random;
import java.lang.Thread;

/* Issues


/*
Gear Ideas
Weapons:
- basic sword (starter)
- steel sword (5)
- titanium sword (10)
- spark alloy sword (15)

Armour:
- basic armour (starter)
- leather armour (5)
- titanium armour (10)
- spark alloy armour (15)

Health pots:
- small (starter)
- medium (5)
- large (10)
- gigantic (15)
*/

public class Combat {
    // base player stats
    public static Player player = new Player(50, 0, 10, 0, 20, 0, null);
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
                    // run game method
                } else if (userInput.equals("3")) {
                    // run shop method
                    displayShop();
                } else if (userInput.equals("4")) {
                    boolean inventoryExit = false;

                    IO.println(
                            "1: Open inventory (unequipped gear and items)\n" +
                                    "2: View your stats (Equipped gear and stats)\n" +
                                    "3: Return to main menu");
                    while (!inventoryExit) {
                        userInput = IO.readln();
                        if (userInput.equals("1")) {
                            IO.println(player.getInventory());
                        } else if (userInput.equals("2")) {
                            IO.println(player.getEquipment());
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

    public static void displayShop() {
        /*
         * Needs to:
         * - show items based on level
         * - show level up purchase
         * - display current player sparks
         * - have menu that shows:
         * 1) level up
         * 2) weapons for sale
         * 3) armour for sale
         * 4) items for sale
         * - when any sale option is selected, display currently available things for
         * purchase (block player from purchasing already owned things
         * in the case of weapons and armour)
         * - the display should have:
         * - name of item
         * - stats for item
         * - price
         * - description
         */
        String userInput = IO.readln();

        Weapon basicSword = new Weapon("Basic Sword", "A beaten up piece of junk. Still better than nothing." +
                "\n+5 att and +5 str.", 50, 5, 5);
        Weapon steelSword = new Weapon("Steel Sword", "This sword has lost its luster, but it works just fine." +
                "\n+10 att and +10 str.", 100, 10, 10);
        Weapon titaniumSword = new Weapon("Titanium Sword",
                "A shiny sword with a blade that can cut through anything." +
                        "\n+15 att and +15 str.",
                150, 15, 15);
        Weapon sparkAlloySword = new Weapon("Spark Alloy Sword",
                "This weapon glistens with lost souls and holds immense power." +
                        "\n+20 att and +20 str.",
                200, 20, 20);

        Armour basicArmour = new Armour("Basic Armour", "A rusted chestplate. Still better than nothing." +
                "+20 hp and +5 def.", 50, 20, 5);
        Armour leatherArmour = new Armour("Leather Armour",
                "The leather has seen better days, but it works just fine." +
                        "\n+40 hp and +10 def.",
                100, 40, 10);
        Armour titaniumArmour = new Armour("Titanium Armour",
                "A shining beauty that can tank even the hardest of hits." +
                        "\n+60 hp and +15 def.",
                150, 60, 15);
        Armour sparkAlloyArmour = new Armour("Spark Alloy Armour",
                "This armour glistens with lost souls and holds immense power." +
                        "\n+80 hp and +20 def.",
                200, 80, 20);

        Item smallHealth = new HealthPot("Small Health Potion", "A small vial filled with red liquid." +
                "\nRestores 20 hp.", 20, 20);
        Item medHealth = new HealthPot("Medium Health Potion", "A small bottle filled with red liquid." +
                "\nRestores 30 hp.", 30, 30);
        Item largeHealth = new HealthPot("Medium Health Potion", "A large bottle filled with red liquid." +
                "\nRestores 50 hp.", 50, 50);
        Item giantHealth = new HealthPot("Giant Health Potion", "A giant bottle filled with red liquid." +
                "\nRestores 70 hp.", 60, 70);

        IO.println("As you enter the shop, a kobold stares at you, and back to the goods laying on the table. " +
                "\nIts clear that these are whats left of previous adventurers. A sign says: 'Will trade items for sparks'.");
        IO.println(
                "\n1: Open level up menu\n2: View weapons for sale\n3: View armour for sale\n4: View items for sale");
        IO.println("Current sparks: " + player.getSparks() + " sparks");

        if (userInput.equals("1")) {

        } else if (userInput.equals("2")) {
            shop.addItem(basicSword);
            if (player.getLevel() <= 5) {
                shop.addItem(steelSword);
            }
            if (player.getLevel() <= 10) {
                shop.addItem(titaniumSword);
            }
            if (player.getLevel() <= 15) {
                shop.addItem(sparkAlloySword);
            }
            IO.println("weapon");

        } else if (userInput.equals("3")) {
            shop.addItem(basicArmour);
            if (player.getLevel() <= 5) {
                shop.addItem(leatherArmour);
            }
            if (player.getLevel() <= 10) {
                shop.addItem(titaniumArmour);
            }
            if (player.getLevel() <= 15) {
                shop.addItem(sparkAlloyArmour);
            }
            IO.println(shop.getItems("armour"));

        } else if (userInput.equals("4")) {
            shop.addItem(smallHealth);
            if (player.getLevel() <= 5) {
                shop.addItem(medHealth);
            }
            if (player.getLevel() <= 10) {
                shop.addItem(largeHealth);
            }
            if (player.getLevel() <= 15) {
                shop.addItem(giantHealth);
            }
            IO.println(shop.getItems("potion"));
        } else {
            IO.println("Invalid Input. Try again.");
        }

    }
}
