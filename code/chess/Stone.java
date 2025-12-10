package code.chess;

public enum Stone implements Chess {

    BLACK("Black Stone", "Black", "●"),
    WHITE("White Stone", "White", "○"),
    EMPTY("Empty", "None", "+");

    private final String name;
    private final String color;
    private final String symbol;

    Stone(String name, String color, String symbol) {
        this.name = name;
        this.color = color;
        this.symbol = symbol;
    }

    public String getName() { return name; }
    public String getColor() { return color; }
    public String getSymbol() { return symbol; }

    public boolean isNUll() {
        return this == EMPTY;
    }

}
