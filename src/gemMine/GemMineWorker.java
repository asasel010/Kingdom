package gemMine;

import utils.Catalogue;

//producer
public class GemMineWorker implements Runnable {
    private final GemDeposit deposit;
    private final MiningStrategy strategy;
    private final String name;

    public GemMineWorker(GemDeposit deposit, MiningStrategy strategy, String name) {
        this.deposit = deposit;
        this.strategy = strategy;
        this.name = name;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Gem gem = strategy.mine();
                deposit.put(gem);
                Catalogue.log(name + " mined " + gem);
            } catch (InterruptedException e) {
                Catalogue.log(name + "was interrupted.");
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
