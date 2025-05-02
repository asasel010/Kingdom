package gemMine;

import java.util.Random;

public class SlowMiningStrategy implements MiningStrategy {
    private final Random rand = new Random();

    @Override
    public Gem mine() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return Gem.values()[rand.nextInt(Gem.values().length-2)];
    }
}
