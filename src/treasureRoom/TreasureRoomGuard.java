package treasureRoom;

import gemMine.Gem;
import utils.Catalogue;

import java.util.List;

//proxy & readers writers problem
public class TreasureRoomGuard implements TreasureRoomDoor {

    private final TreasureRoom treasureRoom;
    private int readers = 0;
    private int writers = 0;
    private int writeRequests = 0;

    public TreasureRoomGuard(TreasureRoom treasureRoom) {
        this.treasureRoom = treasureRoom;
    }

    @Override
    public synchronized void acquireReadAccess(String actorName) {
        Catalogue.log(actorName + " wants to acquire reading access to the Treasure Room.");
        while (writers > 0 || writeRequests > 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                Catalogue.log(actorName + " was interrupted while waiting for read access.");
                Thread.currentThread().interrupt();
                return;
            }
        }
        readers++;
        Catalogue.log(actorName + " has acquired reading access.");
    }

    @Override
    public synchronized void releaseReadAccess(String actorName) {
        readers--;
        Catalogue.log(actorName + " has released reading access.");
        if (readers == 0) {
            notifyAll();
        }
    }

    @Override
    public synchronized void acquireWriteAccess(String actorName) {
        Catalogue.log(actorName + " wants to acquire write access to the Treasure Room.");
        writeRequests++;
        while (readers > 0 || writers > 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                Catalogue.log(actorName + " was interrupted while waiting for write access.");
                Thread.currentThread().interrupt();
                return;
            }
        }
        writeRequests--;
        writers++;
        Catalogue.log(actorName + " has acquired writing access.");
    }

    @Override
    public synchronized void releaseWriteAccess(String actorName) {
        writers--;
        Catalogue.log(actorName + " has released writing access.");
        notifyAll();
    }

    //proxy to treasureRoom
    @Override
    public Gem retrieveValuable() {
        return treasureRoom.retrieveValuable();
    }

    @Override
    public void addValuable(Gem v) {
        treasureRoom.addValuable(v);
    }

    @Override
    public List<Gem> lookAtAllGems() {
        return treasureRoom.lookAtAllGems();
    }
}
