package gemMine;

import utils.Catalogue;

//producer
public class GemMineWorker implements Runnable {
    private final GemDeposit deposit;
    private final MiningStrategy strategy;

    public GemMineWorker(GemDeposit deposit, MiningStrategy strategy) {
        this.deposit = deposit;
        this.strategy = strategy;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Gem gem = strategy.mine();
                deposit.put(gem);
                Catalogue.log("Worker mined " + gem);
            } catch (InterruptedException e) {
                Catalogue.log("Worker interrupted.");
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
