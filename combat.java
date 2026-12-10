import java.util.HashMap;
import java.util.Random;
import java.lang.Thread;

public class combat {

    public static HashMap<String, Integer> playerVals = new HashMap<String, Integer>();
    static {
        playerVals.put("health", 50);
        playerVals.put("defense", 0);
        playerVals.put("attack", 10);
        playerVals.put("strength", 0);
        playerVals.put("level", 1);
    }

    public static void main(String[] args) {
        boolean exit = false;

        // base player stats

        while (exit == false) {

            String userInput = IO.readln().toString();

            IO.println(
                    "As you step into the dungeon, you feel a sense of forboding wrapping around you. Will you manage to escape, or will you be lost to the cavernous labyrinth forever...");
            showMenu();

            while (userInput != null) {
                userInput = IO.readln();
                if (userInput.equals("1")) {

                    showInstructions();
                    IO.println("1: Instructions\n2: Play Game\n3: Enter shop\n4: Exit");

                } else if (userInput.equals("2")) {
                    IO.println("Entering the dungeon...");
                    // int coinCount = 0;
                    try {
                        enemyEncounter();
                    } catch (InterruptedException e) {
                        IO.println(e);
                    }
                    if (playerVals.get("health") <= 0) {
                        IO.println("Your health reached zero. Game Over.");
                        exit = true;
                    }
                    // run game method
                } else if (userInput.equals("3")) {
                    // run shop method
                } else if (userInput.equals("4")) {
                    IO.println("Thanks for playing!");
                    exit = true;

                }
            }

        }

    }

    public static HashMap<String, Integer> createEnemy(
            int minHealth, int maxHealth,
            int minAttack, int maxAttack,
            Integer minDefense, Integer maxDefense,
            Integer minStrength, Integer maxStrength) {
        Random random = new Random();

        HashMap<String, Integer> enemyVals = new HashMap<String, Integer>();

        enemyVals.put("health", random.nextInt(maxHealth - minHealth + 1) + minHealth);
        enemyVals.put("attack", random.nextInt(maxAttack - minAttack + 1) + minAttack);

        if (minDefense != null && maxDefense != null) {
            enemyVals.put("defense", random.nextInt(maxDefense - minDefense + 1) + minDefense);
        }

        if (minStrength != null && maxStrength != null) {
            enemyVals.put("strength", random.nextInt(maxStrength - minStrength + 1) + minStrength);
        }

        return enemyVals;
    }

    public static HashMap<String, Integer> determineEnemyStats(int playerLevel) {
        try {
            if (playerLevel <= 5) {
                HashMap<String, Integer> enemy = createEnemy(20, 40, 5, 10, 0, 0, 0, 0);
                return enemy;
            } else if (playerLevel <= 10) {
                HashMap<String, Integer> enemy = createEnemy(40, 60, 10, 15, 0, 10, 0, 10);
                return enemy;
            } else if (playerLevel <= 15) {
                HashMap<String, Integer> enemy = createEnemy(40, 60, 15, 20, 5, 15, 5, 15);
                return enemy;
            } else if (playerLevel <= 20) {
                HashMap<String, Integer> enemy = createEnemy(60, 80, 20, 25, 10, 20, 10, 20);
            }

        } catch (IllegalArgumentException e) {
            IO.println(e.getMessage());
        }

        return null;
    }

    public static void showMenu() {

        IO.println("Welcome to Battle Spark, a simple CLI RPG. Please view the menu below for commands.");
        IO.println("1: Instructions\n2: Play Game\n3: Shop\n4: Exit");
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

    public static void runGame() {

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
        int playerDamage = playerVals.get("attack") * (1 + playerVals.get("strength"));

        HashMap<String, Integer> enemy = determineEnemyStats(playerVals.get("level"));
        int sparksEarned = calculateSparksEarned(playerVals.get("level"));

        IO.println("A wild " + randomEnemy + " appeared! Ready your weapon!");

        int enemyDamage = enemy.get("attack") * (1 + enemy.get("strength"));

        int damageDealt = (playerDamage * (1 + playerVals.get("strength") / 100))
                * (1 - enemy.get("defense") / 100);
        int damageTaken = (enemyDamage * (1 + enemy.get("strength") / 100)) * (1 - playerVals.get("defense") / 100);

        if (damageDealt < 0) {
            damageDealt = 0;
        }
        if (damageTaken < 0) {
            damageTaken = 0;
        }
        if (playerVals.get("health") < 0) {
            playerVals.put("health", 0);
        }
        if (enemy.get("health") < 0) {
            enemy.put("health", 0);
        }

        IO.println("The " + randomEnemy + " has " + enemy.get("health") + " health and " + enemy.get("attack")
                + " attack.");

        if (whoGoesFirst == 0) {
            IO.println("You have an advantage over the enemy and go first!");
        } else if (whoGoesFirst == 1) {
            IO.println("The enemy has advantage and goes first!");
        } else {
            throw new IllegalArgumentException(
                    "The variable 'whoGoesFirst' must have a value of either 0 or 1.");
        }
        while (enemy.get("health") > 0 && playerVals.get("health") > 0) {
            if (whoGoesFirst == 0) {

                IO.println("You attack and deal " + damageDealt + " damage!");
                enemy.put("health", enemy.get("health") - damageDealt);
                IO.println("The enemies health is " + enemy.get("health") + ".");

                Thread.sleep(200);

                IO.println("The enemy attacks and deals " + damageTaken + " damage!");
                playerVals.put("health", playerVals.get("health") - damageTaken);
                IO.println("Your health is " + playerVals.get("health") + ".");

                Thread.sleep(200);

            } else if (whoGoesFirst == 1) {

                IO.println("The enemy attacks and deals " + damageTaken + " damage!");
                playerVals.put("health", playerVals.get("health") - damageTaken);
                IO.println("Your health is " + playerVals.get("health") + ".");

                Thread.sleep(200);

                IO.println("You attack and deal " + damageDealt + " damage!");
                enemy.put("health", enemy.get("health") - damageDealt);
                IO.println("The enemies health is " + enemy.get("health") + ".");

                Thread.sleep(200);

            } else {
                throw new IllegalArgumentException(
                        "The variable 'whoGoesFirst' must have a value of either 0 or 1.");
            }
        }
        if (enemy.get("health") <= 0) {
            IO.println("The " + randomEnemy + " has been slain! You feel its life force flow into you and gain "
                    + sparksEarned + " sparks.");
        }
    }
}
