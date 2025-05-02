package gemMine;

import utils.Catalogue;
import utils.ListADT;
import utils.MyArrayList;

//blocking queue adapter
public class GemDeposit {
    private final ListADT<Gem> queue = new MyArrayList<>();
    private final int capacity;

    public GemDeposit(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void put(Gem gem) throws InterruptedException {
        while (queue.size() >= capacity) {
            wait();
        }
        queue.add(gem);
        Catalogue.log(gem + " added to the deposit.");
        notifyAll();
    }

    public synchronized Gem take() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        Gem gem = queue.remove(0);
        Catalogue.log(gem + " removed from the deposit.");
        notifyAll();
        return gem;
    }

    public synchronized int size() {
        return queue.size();
    }
}
