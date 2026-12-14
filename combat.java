import java.util.ArrayList;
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
    public static Player player = new Player(50, 0, 10, 0, 1, 0, null);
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
                } else if (userInput.equals("4")) {
                    boolean inventoryExit = false;

                    IO.println(
                            "1: Open inventory (unequipped gear and items)\n" +
                                    "2: View your stats (Equipped gear and stats)\n" +
                                    "3: Return to main menu");
                    while (!inventoryExit) {
                        userInput = IO.readln();
                        if (userInput.equals("1")) {
                            // inventory method
                        } else if (userInput.equals("2")) {
                            // equipped gear hashmap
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
        int enemyDamage = enemy.getAttack() * (1 + enemy.getStrength());
        int damageTaken = (enemyDamage * (1 + enemy.getStrength() / 100)) * (1 - player.getDefense() / 100);

        IO.println("The enemy attacks and deals " + damageTaken + " damage!");
        player.setHealth(player.getHealth() - damageTaken);
        IO.println("Your health is " + player.getHealth() + ".");

    }

    public static void playerAttack(Player player, Enemy enemy) {
        int playerDamage = player.getAttack() * (1 + player.getStrength());
        int damageDealt = (playerDamage * (1 + player.getStrength() / 100))
                * (1 - enemy.getDefense() / 100);

        IO.println("You attack and deal " + damageDealt + " damage!");
        enemy.setHealth(Math.max(0, enemy.getHealth()) - damageDealt);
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
        ArrayList<Weapon> weaponList = new ArrayList<>();
        ArrayList<Armour> armourList = new ArrayList<>();
        ArrayList<Item> itemList = new ArrayList<>();

        IO.println("As you enter the shop, a kobold stares at you, and back to the goods laying on the table." +
                "Its clear that these are whats left of previous adventurers. A sign says: 'Will trade items for sparks'.");
        IO.println(
                "\n1: Open level up menu\n2: View weapons for sale\n3: View armour for sale\n4: View items for sale");
        IO.println("Current sparks: " + player.getSparks() + " sparks");

        if (userInput.equals("1")) {

        } else if (userInput.equals("2")) {

        } else if (userInput.equals("3")) {

        } else if (userInput.equals("4")) {

        } else {
            IO.println("Invalid Input. Try again.");
        }

    }
}