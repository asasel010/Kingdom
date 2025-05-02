package gemMine;

import java.util.HashMap;
import java.util.Map;

public class GemMine {
    private static final Map<String, Gem> gems = new HashMap<>();

    static {
        for (Gem gem : Gem.values()) {
            gems.put(gem.getName(), gem);
        }
    }

    public static Gem getGem(String name) {
        return gems.get(name);
    }
}
