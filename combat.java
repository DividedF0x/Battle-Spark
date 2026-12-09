import java.util.HashMap;
import java.util.Random;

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
                    IO.println("Battle Spark is a text-based RPG that is played on a Command Line Interface (CLI).");
                    IO.println(
                            "Your goal is to reach level 20 and leave the dungeon. Along the way, you will battle enemies of various difficulties and improve your gear.");
                    IO.println(
                            "Each level up you will get stronger, and will have the opportunity to move further along in the dungeon to get closer to the exit. But beware! Enemies will become stronger too.");
                    IO.println(
                            "Do you think you have what it takes? Venture forth and prove yourself a worthy adventurer!");
                    IO.println("1: Instructions\n2: Play Game\n3: Enter shop\n4: Exit");

                } else if (userInput.equals("2")) {
                    IO.println("Entering the dungeon...");
                    //int coinCount = 0;
                        enemyEncounter();
                    
                    IO.println("Your health reached zero. Game Over.");
                    exit = true;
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

    public static void showMenu() {

        IO.println("Welcome to Battle Spark, a simple CLI RPG. Please view the menu below for commands.");
        IO.println("1: Instructions\n2: Play Game\n3: Shop\n4: Exit");
    }

    public static void runGame() {

    }

    public static void enemyEncounter() {
        String[] enemyTypes = { "bat", "goblin", "orc", "kobold", "spider", "slime", "undead" };
        Random random = new Random();
        int index = random.nextInt(enemyTypes.length);
        String randomEnemy = enemyTypes[index];
        int whoGoesFirst = random.nextInt(2);
        int playerDamage = playerVals.get("attack") * (1 + playerVals.get("strength"));

        IO.println("A wild " + randomEnemy + " appeared! Ready your weapon!");
        if (playerVals.get("level") <= 5) {
            HashMap<String, Integer> enemy = createEnemy(20, 40, 10, 15, 0, 0, 0, 0);
            int enemyDamage = enemy.get("attack") * (1 + enemy.get("strength"));

            IO.println("The " + randomEnemy + "has " + enemy.get("health") + " health and " + enemy.get("attack")
                    + " attack.");
            while (enemy.get("health") > 0 && playerVals.get("health") > 0) {
                if (whoGoesFirst == 0) {
                    IO.println("You have an advantage over the enemy and go first!");
                    IO.println(

                            "You attack and deal "
                                    + ((enemy.get("health") * (1 + enemy.get("defense")))
                                            - (playerVals.get("attack") * (1 + playerVals.get("strength"))))
                                    + " damage!");
                                    enemy.put("health", enemy.get("health") - playerDamage);

                    IO.println(
                            "The enemy attacks and deals "
                                    + ((playerVals.get("health") * (1 + playerVals.get("defense")))
                                            - (enemy.get("attack") * (1 + enemy.get("strength"))))
                                    + " damage!");
                                    playerVals.put("health", playerVals.get("health") - enemyDamage);

                
                                } else if (whoGoesFirst == 1) {
                    IO.println("The enemy has advantage and goes first!");
                    IO.println(
                            "The enemy attacks and deals "
                                    + ((playerVals.get("health") * (1 + playerVals.get("defense")))
                                            - (enemy.get("attack") * (1 + enemy.get("strength"))))
                                    + " damage!");
                                    playerVals.put("health", playerVals.get("health") - enemyDamage);
                    IO.println(
                            "You attack and deal "
                                    + ((enemy.get("health") * (1 + enemy.get("defense")))
                                            - (playerVals.get("attack") * (1 + playerVals.get("strength"))))
                                    + " damage!");
                                    enemy.put("health", enemy.get("health") - playerDamage);

                }
                else {
                    throw new IllegalArgumentException("The variable 'whoGoesFirst' must have a value of either 0 or 1.");
                }
            }
        }
    }

    public static void whoGoesFirst(String firstAttacker) {
        if (firstAttacker.equalsIgnoreCase("player")) {

        } else if (firstAttacker.equalsIgnoreCase("enemy")) {

        } else {
            throw new IllegalArgumentException("Method parameter must be either 'player' or 'enemy'. ");
        }
    }
}
