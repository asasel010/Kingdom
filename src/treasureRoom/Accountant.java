package treasureRoom;

import gemMine.Gem;
import utils.Catalogue;

import java.util.List;

//proxy reader
public class Accountant implements Runnable {
    private final TreasureRoomDoor treasureRoom;
    private final String name;

    public Accountant(TreasureRoomDoor treasureRoom, String name) {
        this.treasureRoom = treasureRoom;
        this.name = name;
    }

    @Override
    public void run() {
        while (true) {
            try {
                treasureRoom.acquireReadAccess(name);

                List<Gem> gems = treasureRoom.lookAtAllGems();
                int totalValue = 0;
                for (Gem gem : gems) {
                    totalValue += gem.getValue();
                }
                Catalogue.log(name + " counted total treasure worth: " + totalValue);

                treasureRoom.releaseReadAccess(name);

                Thread.sleep(10000);
            } catch (InterruptedException e) {
                Catalogue.log(name + " was interrupted.");
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
