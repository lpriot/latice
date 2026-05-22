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
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public Type getType() {
        return this.type;
    }
    
    public boolean haveTile() {
    	if (this.tile == null) {
    		return false;
    	}
    	else {
    		return true;
    	}
    }

    public Tiles getTile() {
        return this.tile;
    }
    
    public void setTile(Tiles tile) {
    	this.tile = tile;
    }
}