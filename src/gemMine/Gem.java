package gemMine;

//multiton
public enum Gem {
    DIAMOND("Diamond", 1000),
    RUBY("Ruby", 500),
    SAPPHIRE("Sapphire", 400),
    JEWEL("Jewel", 200),
    GOLD("Gold", 50),
    COPPER("Copper", 1);

    private final String name;
    private final int value;

    Gem(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return name;
    }
}
