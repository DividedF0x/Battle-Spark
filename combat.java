import java.util.HashMap;
import java.util.Random;

public class combat {
    public static void main(String[] args) {
        boolean exit = false;

        // base player stats
        HashMap<String, Integer> playerVals = new HashMap<String, Integer>();
        playerVals.put("health", 50);
        playerVals.put("defense", 0);
        playerVals.put("attack", 10);
        playerVals.put("strength", 0);

        while (exit == false) {

        }
    
        
        
    }


    public static HashMap<String, Integer> createEnemy(
        int minHealth, int maxHealth,
        int minAttack, int maxAttack,
        Integer minDefense, Integer maxDefense,
        Integer minStrength, Integer maxStrength
    ) {
        Random random = new Random();

        HashMap<String, Integer> enemyVals = new HashMap<String, Integer>();

        enemyVals.put("health", random.nextInt(maxHealth - minHealth + 1) + minHealth);
        enemyVals.put("attack", random.nextInt(maxAttack - minAttack + 1) + minAttack);
        
        if(minDefense != null && maxDefense != null) {
            enemyVals.put("defense", random.nextInt(maxDefense - minDefense + 1) + minDefense);
        }   

        if(minStrength != null && maxStrength != null) {
            enemyVals.put("strength", random.nextInt(maxStrength - minStrength + 1) + minStrength);
        }

        return enemyVals;
    }
}

