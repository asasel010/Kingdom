package treasureRoom;

import gemMine.Gem;
import utils.Catalogue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//proxy writer
public class King implements Runnable {

    private final TreasureRoomDoor treasureRoom;
    private final Random random = new Random();
    private final String name = "King";

    public King(TreasureRoomDoor treasureRoom) {
        this.treasureRoom = treasureRoom;
    }

    @Override
    public void run() {
        while (true) {
            int partyCost = 2500 + random.nextInt(2500);
            Catalogue.log(name + " wants to throw a party! It's cost: " + partyCost);

            treasureRoom.acquireWriteAccess(name);
            try {
                List<Gem> takenGems = new ArrayList<>();
                int gatheredValue = 0;
                Gem gem;


                while ((gem = treasureRoom.retrieveValuable()) != null) {
                    takenGems.add(gem);
                    gatheredValue += gem.getValue();
                    Catalogue.log(name + " took " + gem + " (Total gathered: " + gatheredValue + ")");
                    if (gatheredValue >= partyCost) {
                        break;
                    }
                }

                if (gatheredValue >= partyCost) {
                    Catalogue.log(name + " invites everyone to the party! It cost: " + gatheredValue);
                    Thread.sleep(2000);
                } else {
                    Catalogue.log(name + " doesn't have enough gems. Cancelling the party and returning gems.");
                    for (Gem g : takenGems) {
                        treasureRoom.addValuable(g);
                        Catalogue.log(name + " returned " + g);
                        Thread.sleep(500);
                    }
                }
                treasureRoom.releaseWriteAccess(name);

                Thread.sleep(10000);
            } catch (InterruptedException e) {
                Catalogue.log(name + " was interrupted while preparing the party.");
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}