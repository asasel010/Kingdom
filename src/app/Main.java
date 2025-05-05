package app;

import gemMine.*;
import treasureRoom.*;
import utils.Catalogue;

public class Main {
    public static void main(String[] args) {
        TreasureRoom treasureRoom = new TreasureRoom();
        TreasureRoomDoor guardedTreasureRoom = new TreasureRoomGuard(treasureRoom);

        GemDeposit deposit = new GemDeposit(10);

        MiningStrategy strategy1 = new FastMiningStrategy();
        MiningStrategy strategy2 = new SlowMiningStrategy();

        Thread worker1 = new Thread(new GemMineWorker(deposit, strategy1, "Worker-1"));
        Thread worker2 = new Thread(new GemMineWorker(deposit, strategy2, "Worker-2"));

        Thread transporter1 = new Thread(new GemTransporter(deposit, guardedTreasureRoom, "Transporter-1"));
        Thread transporter2 = new Thread(new GemTransporter(deposit, guardedTreasureRoom, "Transporter-2"));

        Thread accountant1 = new Thread(new Accountant(guardedTreasureRoom, "Accountant-1"));

        Thread king = new Thread(new King(guardedTreasureRoom));

        worker1.start();
        worker2.start();
        transporter1.start();
        transporter2.start();
        accountant1.start();
        king.start();

        try {
            Thread.sleep(100000);
        } catch (InterruptedException e) {
            Catalogue.log("Simulation interrupted.");
        }

        worker1.interrupt();
        worker2.interrupt();
        transporter1.interrupt();
        transporter2.interrupt();
        accountant1.interrupt();
        king.interrupt();
    }
}
