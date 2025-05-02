package gemMine;

import utils.Catalogue;

import java.util.ArrayList;
import java.util.List;

//consumer
public class GemTransporter implements Runnable {
    private final GemDeposit deposit;

    public GemTransporter(GemDeposit deposit) {
        this.deposit = deposit;
    }

    @Override
    public void run() {
        while (true) {
            try {
                int targetValue = 2000;
                int total = 0;
                List<Gem> cargo = new ArrayList<>();

                while (total < targetValue) {
                    Gem gem = deposit.take();
                    cargo.add(gem);
                    total += gem.getValue();
                }

                Catalogue.log("Transporting cargo worth: " + total + " consisting of: " + cargo);
                //Thread.sleep(5000);
            } catch (InterruptedException e) {
                Catalogue.log("Transporter interrupted.");
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
