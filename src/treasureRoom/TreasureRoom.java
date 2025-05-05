package treasureRoom;

import gemMine.Gem;
import utils.Catalogue;

import java.util.ArrayList;
import java.util.List;

public class TreasureRoom implements TreasureRoomDoor {
    private List<Gem> gems;

    public TreasureRoom() {
        gems = new ArrayList<>();
    }

    // access methods
    public synchronized void acquireReadAccess(String actorName) {
        Catalogue.log(actorName + " has entered the treasure room");
    }

    public synchronized void acquireWriteAccess(String actorName) {
        Catalogue.log(actorName + " has entered the treasure room");
    }

    public synchronized void releaseReadAccess(String actorName) {
        Catalogue.log(actorName + " has left the treasure room");
    }

    public synchronized void releaseWriteAccess(String actorName) {
        Catalogue.log(actorName + " has left the treasure room");
    }

    // interact methods
    public Gem retrieveValuable() {
        Gem v = null;
        if (!gems.isEmpty()) {
            v = gems.removeFirst();
        }
        return v;
    }

    public void addValuable(Gem v) {
        gems.add(v);
    }

    @Override
    public List<Gem> lookAtAllGems() {
        return new ArrayList<Gem>(gems);
    }
}