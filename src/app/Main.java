package app;

import gemMine.*;
import utils.Catalogue;

public class Main {
    public static void main(String[] args) {
        GemDeposit deposit = new GemDeposit(10); // Max 10 gems at once
        MiningStrategy strategy1 = new SlowMiningStrategy();
        MiningStrategy strategy2 = new FastMiningStrategy();

        Thread worker1 = new Thread(new GemMineWorker(deposit, strategy1), "Worker-1");
        Thread worker2 = new Thread(new GemMineWorker(deposit, strategy2), "Worker-2");

        Thread transporter1 = new Thread(new GemTransporter(deposit), "Transporter-1");
        Thread transporter2 = new Thread(new GemTransporter(deposit), "Transporter-2");

        worker1.start();
        worker2.start();
        transporter1.start();
        transporter2.start();

        try {
            Thread.sleep(100000);
        } catch (InterruptedException e) {
            Catalogue.log("Simulation interrupted.");
        }

        worker1.interrupt();
        worker2.interrupt();
        transporter1.interrupt();
        transporter2.interrupt();
    }
}
