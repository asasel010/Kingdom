package gemMine;

import treasureRoom.TreasureRoomDoor;
import utils.Catalogue;

import java.util.ArrayList;
import java.util.List;

//consumer
public class GemTransporter implements Runnable {
    private final GemDeposit deposit;
    private final TreasureRoomDoor treasureRoom;
    private final String name;

    public GemTransporter(GemDeposit deposit, TreasureRoomDoor treasureRoom, String name) {
        this.deposit = deposit;
        this.treasureRoom = treasureRoom;
        this.name = name;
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
                Catalogue.log(name + " transporting cargo worth: " + total + ", containing: " + cargo);

                treasureRoom.acquireWriteAccess(name);
                try {
                    for (Gem gem : cargo) {
                        treasureRoom.addValuable(gem);
                        Catalogue.log(name + " added " + gem + " to the treasure room.");
                        Thread.sleep(500);
                    }
                } finally {
                    treasureRoom.releaseWriteAccess(name);
                    cargo.clear();
                }

            } catch (InterruptedException e) {
                Catalogue.log(name + " was interrupted during transport.");
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
