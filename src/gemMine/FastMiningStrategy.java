package gemMine;

import java.util.Random;

public class FastMiningStrategy implements MiningStrategy {
    private final Random rand = new Random();

    @Override
    public Gem mine() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        //mines whatever
        return Gem.values()[rand.nextInt(Gem.values().length)];
    }
}
