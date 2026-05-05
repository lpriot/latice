package latice.model;

public class Position {
    private int x;
    private int y;
    private Type type;
    private Tiles tile;

    public Position(int x, int y, Type type, Tiles tile) {
        this.x = x;
        this.y = y;
        this.type = type;
        this.tile = tile;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Type getType() {
        return type;
    }

    public Tiles getTile() {
        return tile;
    }
}